public class Task1 {
    public static void main(String[] args) {
        int width = 23;   // ширина (колонки)
        int height = 11;  // высота (строки)

        for (int i = 1; i <= height; i++) {
            System.out.print("номер строки: " + i + " ");
            int z = 0;
            for (int j = 1; j <= width; j++) {
                System.out.print("+");
                z++;
            }
            System.out.println(" Количество символов в строке " + z);
        }
    }
}
