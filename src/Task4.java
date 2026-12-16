public class Task4 {
    public static void main(String[] args) {
        int size = 8;
        int[][] array = new int[size][size];

        // заполняем только нижнюю левую часть (треугольник)
        for (int i = 0; i < size; i++) {
            for (int j = 0; j <= i; j++) {
                array[i][j] = 1;
            }
        }

        // выводим треугольник
        for (int i = 0; i < size; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
