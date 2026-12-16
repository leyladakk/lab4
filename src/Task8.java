import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст для шифрования:");
        String text = scanner.nextLine();

        System.out.println("Введите ключ:");
        int key = scanner.nextInt();
        scanner.nextLine(); // очистка буфера

        String encrypted = encrypt(text, key);
        System.out.println("Текст после преобразования: " + encrypted);

        System.out.println("Выполнить обратное преобразование? (y/n)");
        String answer = scanner.nextLine().trim();

        if (answer.equalsIgnoreCase("y")) {
            String decrypted = encrypt(encrypted, -key);
            System.out.println("Текст после обратного преобразования: " + decrypted);
        } else if (answer.equalsIgnoreCase("n")) {
            System.out.println("До свидания!");
        } else {
            System.out.println("Введите корректный ответ");
        }

        scanner.close();
    }

    /**
     * Шифрует строку сдвигом символов по кодовой таблице.
     * @param text исходная строка
     * @param shift сдвиг (ключ). Отрицательный сдвиг — расшифровка.
     * @return преобразованная строка
     */
    public static String encrypt(String text, int shift) {
        char[] chars = text.toCharArray();
        char[] result = new char[chars.length];

        for (int i = 0; i < chars.length; i++) {
            result[i] = (char) (chars[i] + shift);
        }
        return new String(result);
    }
}
