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
        try {
            File file = new File(path);
            // If file doesn't exist, create it
            if (!file.exists()) {
                file.createNewFile();
            }

            BufferedWriter writer = new BufferedWriter(new FileWriter(file));

            // Use a Set to store the types of transformations
            Set<String> transformTypes = new HashSet<>();

            // Write the transformations
            for (Transform2D transform : description.getTransforms()) {
                if (transform instanceof AffineTransform2D) {
                    transformTypes.add("Affine2D");
                } else if (transform instanceof JuliaTransform) {
                    transformTypes.add("Julia2D");
                }
            }

            // Write the types of transformations to the file
            for (String transformType : transformTypes) {
                writer.write(transformType + "\n");
            }
            // Write the coordinates
            writer.write(description.getMinCoords().getX0() + "," + description.getMinCoords().getX1() + "\n");
            writer.write(description.getMaxCoords().getX0() + "," + description.getMaxCoords().getX1() + "\n");

            // Write the transformations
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
                }
                else if (transform instanceof JuliaTransform julia && !hasWrittenJulia) {
                    Complex c = julia.getComplex();
                    writer.write(c.getRealPart() + "," + c.getImaginaryPart() + "\n");
                    hasWrittenJulia = true;
                }
            }
            writer.flush();
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}



