import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ObjFileManager {
// Чтение модели из файла
    public static Model3D load(String filename) {
        Model3D model = new Model3D();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                // Если строка начинается с "v ", это вершина (vertex)
                if (line.startsWith("v ")) {
                    String[] parts = line.split("\\s+");
                    float x = Float.parseFloat(parts[1]);
                    float y = Float.parseFloat(parts[2]);
                    float z = Float.parseFloat(parts[3]);
                    model.vertices.add(new Vector3f(x, y, z));
                }
                // Если строка начинается с "f ", это грань (face)
                else if (line.startsWith("f ")) {
                    String[] parts = line.split("\\s+");
                    int[] faceIndices = new int[parts.length - 1];
                    for (int i = 1; i < parts.length; i++) {
                        // В OBJ индексы начинаются с 1, а в Java с 0
                        // Иногда там формат "1/2/3", поэтому берем только первую часть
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

    // Сохранение модели в файл
    public static void save(Model3D model, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            // Сначала записываем все вершины
            for (Vector3f vertex : model.vertices) {
                writer.println("v " + vertex.x + " " + vertex.y + " " + vertex.z);
            }
            // Затем записываем все грани
            for (int[] face : model.faces) {
                writer.print("f");
                for (int index : face) {
                    writer.print(" " + (index + 1)); // Возвращаем индексы к формату с 1
                }
                writer.println();
            }
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }
    }
}
