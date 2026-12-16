import java.util.Random;

public class Task6 {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 6;
        int[][] original = new int[rows][cols];
        Random random = new Random();

        // заполняем исходный массив
        System.out.println("Исходный массив (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                original[i][j] = random.nextInt(100);
                System.out.printf("%4d", original[i][j]);
            }
            System.out.println();
        }

        // выбираем случайные индексы для удаления
        int delRow = random.nextInt(rows);
        int delCol = random.nextInt(cols);
        System.out.println("\nУдаляется строка с индексом: " + delRow);
        System.out.println("Удаляется столбец с индексом: " + delCol);

        // создаём новый массив (rows-1) x (cols-1)
        int[][] result = new int[rows - 1][cols - 1];
        int r = 0;
        for (int i = 0; i < rows; i++) {
            if (i == delRow) continue; // пропускаем удаляемую строку
            int c = 0;
            for (int j = 0; j < cols; j++) {
                if (j == delCol) continue; // пропускаем удаляемый столбец
                result[r][c] = original[i][j];
                c++;
            }
            r++;
        }

        // выводим результат
        System.out.println("\nМассив после удаления (" + (rows - 1) + "x" + (cols - 1) + "):");
        for (int i = 0; i < rows - 1; i++) {
            for (int j = 0; j < cols - 1; j++) {
                System.out.printf("%4d", result[i][j]);
            }
            System.out.println();
        }
    }
}
