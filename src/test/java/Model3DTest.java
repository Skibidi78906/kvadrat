import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class Model3DTest {
    @Test void transformsAllVerticesButNotFaces() {
        Model3D model = new Model3D();
        model.vertices.add(new Vector3f(1, 0, 0));
        model.vertices.add(new Vector3f(0, 1, 0));
        model.faces.add(new int[]{0, 1});
        model.applyTransformation(Matrix4f.createTranslation(2, 3, 4));
        assertEquals(3f, model.vertices.get(0).x);
        assertEquals(4f, model.vertices.get(1).y);
        assertArrayEquals(new int[]{0, 1}, model.faces.get(0));
    }

    @Test void emptyModel() {
        Model3D model = new Model3D();
        model.applyTransformation(Matrix4f.createIdentity());
        assertTrue(model.vertices.isEmpty());
    }

    @Test void nullMatrixOnNonemptyModel() {
        Model3D model = new Model3D();
        model.vertices.add(new Vector3f(0, 0, 0));
        assertThrows(NullPointerException.class, () -> model.applyTransformation(null));
    }
}
