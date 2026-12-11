public class Main {
public static void main(String[] args) {
        Model3D model = ObjFileManager.load("input.obj");

        if (model.vertices.isEmpty()) {
            model.vertices.add(new Vector3f(0, 0, 0));
            model.vertices.add(new Vector3f(1, 0, 0));
            model.vertices.add(new Vector3f(0, 1, 0));
            model.faces.add(new int[]{0, 1, 2});
        }

        Matrix4f translateMatrix = Matrix4f.createTranslation(10f, 5f, 0f);

        Matrix4f rotateMatrix = Matrix4f.createRotationZ((float) Math.toRadians(90));

        Matrix4f scaleMatrix = Matrix4f.createScale(2f, 2f, 1f);

        Matrix4f finalMatrix = translateMatrix.multiply(rotateMatrix).multiply(scaleMatrix);

        model.applyTransformation(finalMatrix);

        ObjFileManager.save(model, "output.obj");
        System.out.println("Модель успешно обработана и сохранена в output.obj");
    }
}
