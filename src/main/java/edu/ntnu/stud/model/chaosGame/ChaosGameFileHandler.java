package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.FileOperationException;
import edu.ntnu.stud.model.Validators;
import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import edu.ntnu.stud.model.transformation.JuliaTransform;
import edu.ntnu.stud.model.interfaces.Transform2D;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ChaosGameFileHandler {

    public ChaosGameDescription readFromFile(String path) throws FileNotFoundException {
        try (Scanner scanner = new Scanner(new File(path))) {
            scanner.useDelimiter(",|\\s+");

          // Skip over any comments and identify type of transformation
          String transformType = "";
          while (scanner.hasNext()) {
            String line = scanner.nextLine().trim();
            if (!line.startsWith("#") && !line.isEmpty()) {
              transformType = line;
              break;
            }
          }

          // Read lower left corner coordinates
          String[] lowerLeft = scanner.nextLine().split("#")[0].split(",");
          Vector2D minCoords = new Vector2D(
                  Double.parseDouble(lowerLeft[0].trim()),
                  Double.parseDouble(lowerLeft[1].trim())
          );

          // Read upper right corner coordinates
          String[] upperRight = scanner.nextLine().split("#")[0].split(",");
          Vector2D maxCoords = new Vector2D(
                  Double.parseDouble(upperRight[0].trim()),
                  Double.parseDouble(upperRight[1].trim())
          );

          // Read the transformations
          List<Transform2D> transforms = new ArrayList<>();
          while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.startsWith("#") || line.isEmpty()) continue;

            String[] parts = line.split("#")[0].split(",");
            if (transformType.equals("Affine2D")) {
              System.out.println("Reading matrix values: " + Arrays.toString(parts)); // Add this line
              Matrix2x2 matrix = new Matrix2x2(
                      Double.parseDouble(parts[0].trim()), Double.parseDouble(parts[1].trim()),
                      Double.parseDouble(parts[2].trim()), Double.parseDouble(parts[3].trim())
              );
              Vector2D vector = new Vector2D(
                      Double.parseDouble(parts[4].trim()),
                      Double.parseDouble(parts[5].trim())
              );
              transforms.add(new AffineTransform2D(matrix, vector));
            }
            if (transformType.equals("Julia2D")){
              Complex c = new Complex(
                      Double.parseDouble(parts[0].trim()),
                      Double.parseDouble(parts[1].trim())
              );
              transforms.add(new JuliaTransform(c, 1));
              transforms.add(new JuliaTransform(c, -1));
            }
          }

          scanner.close();

          return new ChaosGameDescription(minCoords, maxCoords, transforms);
        } catch (FileNotFoundException e) {
           Validators.logException(e, "File not found: " + path);
            throw e;
        }
    }

    public void writeToFile(ChaosGameDescription description, String path) throws FileOperationException {
        File file = new File(path);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
            if (!file.exists() && !file.createNewFile()) {
                throw new FileOperationException("Failed to create file: " + path);
            }

            Set<String> transformTypes = extractTransformTypes(description);
      transformTypes.forEach(
          type -> {
            try {
              writer.write(type + "\n");
            } catch (IOException e) {
              Validators.logException(e, "An error occurred while writing to the file: " + path);
            }
          });
            writeCoordinates(writer, description);
            writeTransformations(writer, description);

            writer.flush();
        } catch (IOException e) {
            Validators.logException(e, "An error occurred while writing to the file: " + path);
            throw new FileOperationException("An error occurred while writing to the file: " + path, e);
        }
    }

    private Set<String> extractTransformTypes(ChaosGameDescription description) {
        return description.getTransforms().stream()
                .map(transform -> {
                    if (transform instanceof AffineTransform2D) {
                        return "Affine2D";
                    } else if (transform instanceof JuliaTransform) {
                        return "Julia2D";
                    }
                    return null;
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
    }

    private void writeCoordinates(BufferedWriter writer, ChaosGameDescription description) throws IOException {
        writer.write(description.getMinCoords().getX0() + "," + description.getMinCoords().getX1() + "\n");
        writer.write(description.getMaxCoords().getX0() + "," + description.getMaxCoords().getX1() + "\n");
    }

    private void writeTransformations(BufferedWriter writer, ChaosGameDescription description) throws FileOperationException {
        final boolean[] hasWrittenJulia = {false};
        description.getTransforms().forEach(transform -> {
            try {
                if (transform instanceof AffineTransform2D affine) {
                    writeAffine(writer, affine);
                } else if (transform instanceof JuliaTransform julia && !hasWrittenJulia[0]) {
                    writeJulia(writer, julia, hasWrittenJulia);
                }
            } catch (IOException e) {
                Validators.logException(e, "An error occurred while writing transformations to the file");
                    }
        });
    }

    private static void writeJulia(BufferedWriter writer, JuliaTransform julia, boolean[] hasWrittenJulia) throws IOException {
        Complex c = julia.getComplex();
        writer.write(c.getRealPart() + "," + c.getImaginaryPart() + "\n");
        hasWrittenJulia[0] = true;
    }

    private static void writeAffine(BufferedWriter writer, AffineTransform2D affine) throws IOException {
        Matrix2x2 matrix = affine.getMatrix();
        Vector2D vector = affine.getVector();
        writer.write(matrix.getA00() + "," +
                matrix.getA01() + "," +
                matrix.getA10() + "," +
                matrix.getA11() + "," +
                vector.getX0() + "," +
                vector.getX1() + "\n"
        );
    }

    private static void addJuliaTransformation(String[] parts, List<Transform2D> transforms) {
        Complex c = new Complex(
                Double.parseDouble(parts[0].trim()),
                Double.parseDouble(parts[1].trim())
        );
        transforms.add(new JuliaTransform(c, 1));
        transforms.add(new JuliaTransform(c, -1));
    }

    private static void addAffineTransformation(String[] parts, List<Transform2D> transforms) {
        Matrix2x2 matrix = new Matrix2x2(
                Double.parseDouble(parts[0].trim()), Double.parseDouble(parts[1].trim()),
                Double.parseDouble(parts[2].trim()), Double.parseDouble(parts[3].trim())
        );
        Vector2D vector = new Vector2D(
                Double.parseDouble(parts[4].trim()),
                Double.parseDouble(parts[5].trim())
        );
        transforms.add(new AffineTransform2D(matrix, vector));
    }

    private static Vector2D readMinMaxCoords(Scanner scanner) {
        String[] lowerLeft = scanner.nextLine().split("#")[0].split(",");
        return new Vector2D(
                Double.parseDouble(lowerLeft[0].trim()),
                Double.parseDouble(lowerLeft[1].trim())
        );
    }

    private static String identifyTranformation(Scanner scanner) {
        return Stream.generate(scanner::nextLine)
                .map(String::trim)
                .filter(line -> !line.startsWith("#") && !line.isEmpty())
                .findFirst()
                .orElse("");
    }
}



