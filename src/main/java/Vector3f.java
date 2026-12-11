public class Vector3f {
public float x;
    public float y;
    public float z;

    public Vector3f(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    // Для удобного вывода в консоль
    @Override
    public String toString() {
        return "(" + x + ", " + y + ", " + z + ")";
    }
}
