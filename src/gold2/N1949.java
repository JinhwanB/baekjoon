package gold2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

// 우수 마을
public class N1949 {

    static BufferedReader br;
    static BufferedWriter bw;
    static List<List<Integer>> tree = new ArrayList<>();
    static int[][] dp;
    static int[] person;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine());
        person = new int[n + 1];
        dp = new int[n + 1][2];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            person[i] = Integer.parseInt(st.nextToken());
        }

        for (int i = 0; i <= n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            tree.get(a).add(b);
            tree.get(b).add(a);
        }
        br.close();

        dfs(1, 0);

        bw.write(Math.max(dp[1][0], dp[1][1]) + "");
        bw.flush();
        bw.close();
    }

    private static void dfs(int n, int parent) {
        for (Integer node : tree.get(n)) {
            if (node != parent) {
                dfs(node, n);
                dp[n][0] += Math.max(dp[node][0], dp[node][1]);
                dp[n][1] += dp[node][0];
            }
        }

        dp[n][1] += person[n];
    }
}
