import java.util.Random;

public class Task7 {
    public static void main(String[] args) {
        int rows = 5;
        int cols = 6;
        int[][] array = new int[rows][cols];
        Random random = new Random();

        int value = 1;

        // Заполнение "змейкой":
        // нечётные строки (0,2,4...) — слева направо
        // чётные строки (1,3,5...) — справа налево
        for (int i = 0; i < rows; i++) {
            if (i % 2 == 0) {
                // слева направо
                for (int j = 0; j < cols; j++) {
                    array[i][j] = value++;
                }
            } else {
                // справа налево
                for (int j = cols - 1; j >= 0; j--) {
                    array[i][j] = value++;
                }
            }
        }

        // Вывод массива
        System.out.println("Массив, заполненный змейкой:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%4d", array[i][j]);
            }
            System.out.println();
        }
    }
}
