import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Matrix4fTest {
    private static final float EPS = 0.0001f;

    private void check(Vector3f v, float x, float y, float z) {
        assertEquals(x, v.x, EPS);
        assertEquals(y, v.y, EPS);
        assertEquals(z, v.z, EPS);
    }

    @Test void identity() {
        check(Matrix4f.createIdentity().multiply(new Vector3f(1, 2, 3)), 1, 2, 3);
    }

    @Test void translation() {
        check(Matrix4f.createTranslation(10, -2, 3).multiply(new Vector3f(1, 2, 3)), 11, 0, 6);
    }

    @Test void zeroAndNegativeScale() {
        check(Matrix4f.createScale(0, -2, 0.5f).multiply(new Vector3f(1, 2, 4)), 0, -4, 2);
    }

    @Test void rotationX() {
        check(Matrix4f.createRotationX((float) Math.PI / 2).multiply(new Vector3f(0, 1, 0)), 0, 0, 1);
    }

    @Test void rotationY() {
        check(Matrix4f.createRotationY((float) Math.PI / 2).multiply(new Vector3f(0, 0, 1)), 1, 0, 0);
    }

    @Test void rotationZ() {
        check(Matrix4f.createRotationZ((float) Math.PI / 2).multiply(new Vector3f(1, 0, 0)), 0, 1, 0);
    }

    @Test void zeroRotation() {
        check(Matrix4f.createRotationZ(0).multiply(new Vector3f(1, 2, 3)), 1, 2, 3);
    }

    @Test void operationsOrder() {
        Matrix4f m = Matrix4f.createTranslation(10, 5, 0)
                .multiply(Matrix4f.createRotationZ((float) Math.PI / 2))
                .multiply(Matrix4f.createScale(2, 2, 1));
        check(m.multiply(new Vector3f(1, 0, 0)), 10, 7, 0);
    }

    @Test void nullVectorThrows() {
        assertThrows(NullPointerException.class, () -> Matrix4f.createIdentity().multiply((Vector3f) null));
    }
}
