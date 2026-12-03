package gold3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

// 사회망 서비스(SNS)
public class N2533 {

    static BufferedReader br;
    static BufferedWriter bw;
    static List<List<Integer>> tree = new ArrayList<>();
    static int[][] dp;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine()); // 정점의 수
        dp = new int[n + 1][2];
        visited = new boolean[n + 1];

        for (int i = 0; i <= n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            tree.get(u).add(v);
            tree.get(v).add(u);
        }

        br.close();

        dfs(1);
        
        bw.write(Math.min(dp[1][0], dp[1][1]) + "");
        bw.flush();
        bw.close();
    }

    private static void dfs(int n) {
        visited[n] = true;
        dp[n][0] = 0;
        dp[n][1] = 1;

        for (Integer node : tree.get(n)) {
            if (!visited[node]) {
                dfs(node);
                dp[n][0] += dp[node][1];
                dp[n][1] += Math.min(dp[node][0], dp[node][1]);
            }
        }
    }
}
