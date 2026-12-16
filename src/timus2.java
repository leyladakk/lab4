import java.util.*;

public class timus2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();

        List<String> rules = new ArrayList<>();

        int S_START = 1;
        int S_COUNT = 2;
        int S_MARK = k + 2;
        int S_LEFT = k + 3;
        int S_CHECK0 = k + 4;
        int S_CHECK1 = k + 100;
        int S_CHECK2 = k + 200;
        int S_ONE = k + 5;
        int S_RESTART = k + 6;

        // Старт
        if (k == 1) {
            rules.add(S_START + " - " + S_MARK + " - >");
        } else {
            rules.add(S_START + " - " + S_COUNT + " - >");
        }

        // Счётчик
        for (int s = S_COUNT; s <= k; s++) {
            if (s == k) {
                rules.add(s + " - " + S_MARK + " - >");
            } else {
                rules.add(s + " - " + (s + 1) + " - >");
            }
        }

        // Зачеркнуть и влево
        rules.add(S_MARK + " - " + S_LEFT + " + <");

        // Влево до #
        rules.add(S_LEFT + " - " + S_LEFT + " - <");
        rules.add(S_LEFT + " + " + S_LEFT + " + <");
        rules.add(S_LEFT + " # " + S_CHECK0 + " # >");

        // Проверка
        rules.add(S_CHECK0 + " + " + S_CHECK0 + " + >");
        rules.add(S_CHECK0 + " - " + S_CHECK1 + " - >");
        rules.add(S_CHECK0 + " # " + S_ONE + " # =");

        rules.add(S_CHECK1 + " + " + S_CHECK1 + " + >");
        rules.add(S_CHECK1 + " - " + S_CHECK2 + " - >");
        rules.add(S_CHECK1 + " # " + S_ONE + " # =");

        rules.add(S_CHECK2 + " + " + S_CHECK2 + " + >");
        rules.add(S_CHECK2 + " - " + S_CHECK2 + " - >");
        rules.add(S_CHECK2 + " # " + S_RESTART + " # <");

        // Возврат к началу
        rules.add(S_RESTART + " + " + S_RESTART + " + <");
        rules.add(S_RESTART + " - " + S_RESTART + " - <");
        rules.add(S_RESTART + " # " + S_START + " # >");

        System.out.println(rules.size());
        for (String r : rules) System.out.println(r);
    }
}