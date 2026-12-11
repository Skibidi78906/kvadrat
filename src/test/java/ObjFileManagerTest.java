import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

class ObjFileManagerTest {
    @TempDir Path directory;

    @Test void readAndWrite() throws Exception {
        Path input = directory.resolve("input.obj");
        Files.writeString(input, "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1 2 3\n");
        Model3D model = ObjFileManager.load(input.toString());
        assertEquals(3, model.vertices.size());
        assertArrayEquals(new int[]{0, 1, 2}, model.faces.get(0));
        Path output = directory.resolve("out.obj");
        ObjFileManager.save(model, output.toString());
        Model3D restored = ObjFileManager.load(output.toString());
        assertEquals(3, restored.vertices.size());
        assertArrayEquals(new int[]{0, 1, 2}, restored.faces.get(0));
    }

    @Test void emptyFile() throws Exception {
        Path input = directory.resolve("empty.obj");
        Files.writeString(input, "");
        Model3D model = ObjFileManager.load(input.toString());
        assertTrue(model.vertices.isEmpty());
        assertTrue(model.faces.isEmpty());
    }

    @Test void missingFileReturnsEmptyModel() {
        Model3D model = ObjFileManager.load(directory.resolve("missing.obj").toString());
        assertTrue(model.vertices.isEmpty());
    }

    @Test void invalidNumberThrows() throws Exception {
        Path input = directory.resolve("bad.obj");
        Files.writeString(input, "v abc 0 0\n");
        assertThrows(NumberFormatException.class, () -> ObjFileManager.load(input.toString()));
    }

    @Test void slashIndicesUseOnlyVertexIndex() throws Exception {
        Path input = directory.resolve("slashes.obj");
        Files.writeString(input, "v 0 0 0\nv 1 0 0\nv 0 1 0\nf 1/1/1 2/2/1 3/3/1\n");
        Model3D model = ObjFileManager.load(input.toString());
        assertArrayEquals(new int[]{0, 1, 2}, model.faces.get(0));
    }
}
