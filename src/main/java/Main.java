public class Main {
public static void main(String[] args) {
        // 1. Загружаем модель (замените "input.obj" на ваш файл)
        // Если файла нет, код просто создаст пустую модель
        Model3D model = ObjFileManager.load("input.obj");

        // Если модели нет, создадим простой треугольник для теста
        if (model.vertices.isEmpty()) {
            model.vertices.add(new Vector3f(0, 0, 0));
            model.vertices.add(new Vector3f(1, 0, 0));
            model.vertices.add(new Vector3f(0, 1, 0));
            model.faces.add(new int[]{0, 1, 2});
        }

        // 2. Создаем матрицы преобразований
        // Переместить на (10, 5, 0)
        Matrix4f translateMatrix = Matrix4f.createTranslation(10f, 5f, 0f);

        // Повернуть на 90 градусов вокруг Z (переводим градусы в радианы)
        Matrix4f rotateMatrix = Matrix4f.createRotationZ((float) Math.toRadians(90));

        // Масштабировать (увеличить в 2 раза по X и Y)
        Matrix4f scaleMatrix = Matrix4f.createScale(2f, 2f, 1f);

        // 3. Объединяем все операции.
        // Порядок важен! Сначала масштабируем, потом вращаем, потом двигаем.
        Matrix4f finalMatrix = translateMatrix.multiply(rotateMatrix).multiply(scaleMatrix);

        // 4. Применяем итоговую матрицу к модели
        model.applyTransformation(finalMatrix);

        // 5. Сохраняем результат
        ObjFileManager.save(model, "output.obj");
        System.out.println("Модель успешно обработана и сохранена в output.obj");
    }
}
