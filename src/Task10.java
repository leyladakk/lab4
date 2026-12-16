import java.util.Scanner;

public class Task10 {

    // Собственный алфавит: заглавные и строчные русские буквы, пробел, знаки препинания
    private static final String ALPHABET =
            "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯ" +
                    "абвгдеёжзийклмнопрстуфхцчшщъыьэюя" +
                    " ,.!?-";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст для шифрования:");
        String text = scanner.nextLine();

        System.out.println("Введите ключ:");
        int key = scanner.nextInt();
        scanner.nextLine(); // очистка буфера после nextInt()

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
     * Шифрует/расшифровывает строку циклическим сдвигом по собственному алфавиту.
     *
     * @param text  исходная строка
     * @param shift сдвиг (ключ). Отрицательное значение — обратное преобразование.
     * @return преобразованная строка
     */
    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();
        int alphabetLength = ALPHABET.length();

        // Приводим сдвиг к диапазону [0, alphabetLength)
        int normalizedShift = ((shift % alphabetLength) + alphabetLength) % alphabetLength;

        for (char c : text.toCharArray()) {
            int index = ALPHABET.indexOf(c);

            if (index == -1) {
                // Символа нет в алфавите — оставляем без изменений
                result.append(c);
            } else {
                int newIndex = (index + normalizedShift) % alphabetLength;
                result.append(ALPHABET.charAt(newIndex));
            }
        }

        return result.toString();
    }
}