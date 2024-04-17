package edu.ntnu.stud.model.chaosGame;

import edu.ntnu.stud.model.math.Complex;
import edu.ntnu.stud.model.math.Matrix2x2;
import edu.ntnu.stud.model.math.Vector2D;
import edu.ntnu.stud.model.transformation.AffineTransform2D;
import edu.ntnu.stud.model.transformation.JuliaTransform;
import edu.ntnu.stud.model.transformation.Transform2D;

import java.io.*;
import java.util.*;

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
            throw new FileNotFoundException("File not found");
        }
    }
    public void writeToFile(ChaosGameDescription description, String path) {
        File file = new File(path);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) { // false to overwrite
            if (!file.exists() && !file.createNewFile()) {
                System.out.println("Failed to create file: " + path);
                return;
            }

            Set<String> transformTypes = extractTransformTypes(description);
            for (String transformType : transformTypes) {
                writer.write(transformType + "\n");
            }

            writeCoordinates(writer, description);
            writeTransformations(writer, description);

            writer.flush(); // Optional here because closing will flush automatically
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private Set<String> extractTransformTypes(ChaosGameDescription description) {
        Set<String> transformTypes = new HashSet<>();
        for (Transform2D transform : description.getTransforms()) {
            if (transform instanceof AffineTransform2D) {
                transformTypes.add("Affine2D");
            } else if (transform instanceof JuliaTransform) {
                transformTypes.add("Julia2D");
            }
        }
        return transformTypes;
    }

    private void writeCoordinates(BufferedWriter writer, ChaosGameDescription description) throws IOException {
        writer.write(description.getMinCoords().getX0() + "," + description.getMinCoords().getX1() + "\n");
        writer.write(description.getMaxCoords().getX0() + "," + description.getMaxCoords().getX1() + "\n");
    }

    private void writeTransformations(BufferedWriter writer, ChaosGameDescription description) throws IOException {
        boolean hasWrittenJulia = false;
        for (Transform2D transform : description.getTransforms()) {
            if (transform instanceof AffineTransform2D affine) {
                Matrix2x2 matrix = affine.getMatrix();
                Vector2D vector = affine.getVector();
                writer.write(matrix.getA00() + "," +
                        matrix.getA01() + "," +
                        matrix.getA10() + "," +
                        matrix.getA11() + "," +
                        vector.getX0() + "," +
                        vector.getX1() + "\n"
                );
            } else if (transform instanceof JuliaTransform julia && !hasWrittenJulia) {
                Complex c = julia.getComplex();
                writer.write(c.getRealPart() + "," + c.getImaginaryPart() + "\n");
                hasWrittenJulia = true;
            }
        }
    }

}



