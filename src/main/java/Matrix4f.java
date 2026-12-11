public class Matrix4f {
// Матрица 4 на 4. Храним как двумерный массив.
    public float[][] matrix = new float[4][4];

    // Создает единичную матрицу (по диагонали 1, остальное 0)
    public static Matrix4f createIdentity() {
        Matrix4f m = new Matrix4f();
        m.matrix[0][0] = 1; m.matrix[1][1] = 1;
        m.matrix[2][2] = 1; m.matrix[3][3] = 1;
        return m;
    }

    // Матрица перемещения
    public static Matrix4f createTranslation(float tx, float ty, float tz) {
        Matrix4f m = createIdentity();
        m.matrix[0][3] = tx;
        m.matrix[1][3] = ty;
        m.matrix[2][3] = tz;
        return m;
    }

    // Матрица масштабирования
    public static Matrix4f createScale(float sx, float sy, float sz) {
        Matrix4f m = createIdentity();
        m.matrix[0][0] = sx;
        m.matrix[1][1] = sy;
        m.matrix[2][2] = sz;
        return m;
    }

    // Матрица поворота вокруг оси X (угол в радианах)
    public static Matrix4f createRotationX(float angleRad) {
        Matrix4f m = createIdentity();
        float cos = (float) Math.cos(angleRad);
        float sin = (float) Math.sin(angleRad);
        m.matrix[1][1] = cos; m.matrix[1][2] = -sin;
        m.matrix[2][1] = sin; m.matrix[2][2] = cos;
        return m;
    }

    // Матрица поворота вокруг оси Y
    public static Matrix4f createRotationY(float angleRad) {
        Matrix4f m = createIdentity();
        float cos = (float) Math.cos(angleRad);
        float sin = (float) Math.sin(angleRad);
        m.matrix[0][0] = cos;  m.matrix[0][2] = sin;
        m.matrix[2][0] = -sin; m.matrix[2][2] = cos;
        return m;
    }

    // Матрица поворота вокруг оси Z
    public static Matrix4f createRotationZ(float angleRad) {
        Matrix4f m = createIdentity();
        float cos = (float) Math.cos(angleRad);
        float sin = (float) Math.sin(angleRad);
        m.matrix[0][0] = cos; m.matrix[0][1] = -sin;
        m.matrix[1][0] = sin; m.matrix[1][1] = cos;
        return m;
    }

    // Умножение матрицы на вектор (для применения трансформации)
    public Vector3f multiply(Vector3f v) {
        float newX = matrix[0][0] * v.x + matrix[0][1] * v.y + matrix[0][2] * v.z + matrix[0][3];
        float newY = matrix[1][0] * v.x + matrix[1][1] * v.y + matrix[1][2] * v.z + matrix[1][3];
        float newZ = matrix[2][0] * v.x + matrix[2][1] * v.y + matrix[2][2] * v.z + matrix[2][3];
        return new Vector3f(newX, newY, newZ);
    }

    // Умножение матрицы на матрицу (чтобы объединить несколько операций)
    public Matrix4f multiply(Matrix4f other) {
        Matrix4f result = new Matrix4f();
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                for (int i = 0; i < 4; i++) {
                    result.matrix[row][col] += this.matrix[row][i] * other.matrix[i][col];
                }
            }
        }
        return result;
    }
}
