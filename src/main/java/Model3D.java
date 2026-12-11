import java.util.ArrayList;
import java.util.List;

public class Model3D {
// Список всех вершин (точек) модели
    public List<Vector3f> vertices = new ArrayList<>();
    // Список граней. Каждая грань - это массив индексов вершин (например: 1, 2, 3)
    public List<int[]> faces = new ArrayList<>();

    // Применяет матрицу ко всем вершинам модели
    public void applyTransformation(Matrix4f matrix) {
        for (int i = 0; i < vertices.size(); i++) {
            vertices.set(i, matrix.multiply(vertices.get(i)));
        }
    }
}
