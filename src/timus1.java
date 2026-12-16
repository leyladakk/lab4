import java.util.*;
import java.io.*;

public class timus1 {
    static final double INF = 1e18;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        double vWalk = Double.parseDouble(st.nextToken());
        double vMetro = Double.parseDouble(st.nextToken());

        int n = Integer.parseInt(br.readLine().trim());
        double[] x = new double[n];
        double[] y = new double[n];
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            x[i] = Double.parseDouble(st.nextToken());
            y[i] = Double.parseDouble(st.nextToken());
        }

        // Матрица времени в метро
        double[][] metro = new double[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(metro[i], INF);
            metro[i][i] = 0;
        }

        // Читаем рёбра до пары 0 0
        while (true) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            if (u == 0 && v == 0) break;
            u--; v--; // 1-based -> 0-based
            double d = Math.hypot(x[u] - x[v], y[u] - y[v]);
            double t = d / vMetro;
            if (t < metro[u][v]) {
                metro[u][v] = t;
                metro[v][u] = t;
            }
        }

        st = new StringTokenizer(br.readLine());
        double ax = Double.parseDouble(st.nextToken());
        double ay = Double.parseDouble(st.nextToken());
        st = new StringTokenizer(br.readLine());
        double bx = Double.parseDouble(st.nextToken());
        double by = Double.parseDouble(st.nextToken());

        // Флойд-Уоршелл + восстановление пути
        int[][] next = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                next[i][j] = (i == j) ? i : (metro[i][j] < INF ? j : -1);
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                if (metro[i][k] >= INF) continue;
                for (int j = 0; j < n; j++) {
                    if (metro[k][j] >= INF) continue;
                    double cand = metro[i][k] + metro[k][j];
                    if (cand < metro[i][j]) {
                        metro[i][j] = cand;
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        // Вариант 1: только пешком
        double bestTime = Math.hypot(ax - bx, ay - by) / vWalk;
        int bestI = -1, bestJ = -1;

        // Вариант 2: через метро
        for (int i = 0; i < n; i++) {
            double toStation = Math.hypot(ax - x[i], ay - y[i]) / vWalk;
            for (int j = 0; j < n; j++) {
                if (metro[i][j] >= INF) continue;
                double fromStation = Math.hypot(x[j] - bx, y[j] - by) / vWalk;
                double total = toStation + metro[i][j] + fromStation;
                if (total < bestTime) {
                    bestTime = total;
                    bestI = i;
                    bestJ = j;
                }
            }
        }

        // Вывод времени
        System.out.printf(Locale.US, "%.6f%n", bestTime);

        // Вывод маршрута
        if (bestI == -1) {
            // только пешком — станций не посещаем
            System.out.println("0");
        } else {
            List<Integer> path = new ArrayList<>();
            int cur = bestI;
            while (cur != bestJ) {
                path.add(cur);
                cur = next[cur][bestJ];
            }
            path.add(bestJ);

            StringBuilder sb = new StringBuilder();
            sb.append(path.size());
            for (int s : path) {
                sb.append(" ").append(s + 1); // обратно в 1-based
            }
            System.out.println(sb);
        }
    }
}
