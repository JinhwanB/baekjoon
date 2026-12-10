package gold1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

// RGB트리
public class N27501 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int n;
    static List<List<Integer>> tree = new ArrayList<>();
    static int[][] light;
    static int[][] dp;
    static char[] result;
    static char[] colors = {'R', 'G', 'B'};

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        n = Integer.parseInt(br.readLine()); // 전구의 수

        for (int i = 0; i <= n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            tree.get(s).add(e);
            tree.get(e).add(s);
        }

        light = new int[n + 1][3];
        for (int i = 1; i <= n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int g = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            light[i][0] = r;
            light[i][1] = g;
            light[i][2] = b;
        }
        br.close();

        dp = new int[n + 1][3];
        dfs(1, -1);
        int max = Math.max(Math.max(dp[1][0], dp[1][1]), dp[1][2]);
        bw.write(max + "\n");

        result = new char[n + 1];
        trace(1, -1, -1);
        for (int i = 1; i <= n; i++) {
            bw.write(result[i]);
        }

        bw.flush();
        bw.close();
    }

    private static void dfs(int s, int p) {
        List<Integer> list = new ArrayList<>();
        for (Integer next : tree.get(s)) {
            if (next != p) {
                list.add(next);
                dfs(next, s);
            }
        }

        dp[s][0] = light[s][0];
        dp[s][1] = light[s][1];
        dp[s][2] = light[s][2];

        if (list.isEmpty()) {
            return;
        }

        for (Integer child : list) {
            dp[s][0] += Math.max(dp[child][1], dp[child][2]);
            dp[s][1] += Math.max(dp[child][0], dp[child][2]);
            dp[s][2] += Math.max(dp[child][0], dp[child][1]);
        }
    }

    private static void trace(int s, int p, int parentColor) {
        int color = -1;
        for (int i = 0; i < 3; i++) {
            if (i == parentColor) {
                continue;
            }

            if (color == -1 || dp[s][i] > dp[s][color]) {
                color = i;
            }
        }

        result[s] = colors[color];

        for (Integer next : tree.get(s)) {
            if (next != p) {
                trace(next, s, color);
            }
        }
    }
}
