import java.util.ArrayList;
import java.util.List;

public class Model3D {
    public List<Vector3f> vertices = new ArrayList<>();
    public List<int[]> faces = new ArrayList<>();

    public void applyTransformation(Matrix4f matrix) {
        for (int i = 0; i < vertices.size(); i++) {
            vertices.set(i, matrix.multiply(vertices.get(i)));
        }
    }
}
