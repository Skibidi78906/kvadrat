import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ObjFileManager {
    public static Model3D load(String filename) {
        Model3D model = new Model3D();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("v ")) {
                    String[] parts = line.split("\\s+");
                    float x = Float.parseFloat(parts[1]);
                    float y = Float.parseFloat(parts[2]);
                    float z = Float.parseFloat(parts[3]);
                    model.vertices.add(new Vector3f(x, y, z));
                }
                else if (line.startsWith("f ")) {
                    String[] parts = line.split("\\s+");
                    int[] faceIndices = new int[parts.length - 1];
                    for (int i = 1; i < parts.length; i++) {
                        String[] indices = parts[i].split("/");
                        faceIndices[i - 1] = Integer.parseInt(indices[0]) - 1;
                    }
                    model.faces.add(faceIndices);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
        return model;
    }

    public static void save(Model3D model, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Vector3f vertex : model.vertices) {
                writer.println("v " + vertex.x + " " + vertex.y + " " + vertex.z);
            }
            for (int[] face : model.faces) {
                writer.print("f");
                for (int index : face) {
                    writer.print(" " + (index + 1));
                }
                writer.println();
            }
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }
    }
}
