package gold5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

// 트리와 쿼리
public class N15681 {

    static BufferedReader br;
    static BufferedWriter bw;
    static List<List<Integer>> tree = new ArrayList<>();
    static boolean[] visited;
    static int[] dp;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()); // 정점의 수
        int r = Integer.parseInt(st.nextToken()); // 루트
        int q = Integer.parseInt(st.nextToken()); // 쿼리의 수
        dp = new int[n + 1];
        visited = new boolean[n + 1];

        for (int i = 0; i <= n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            tree.get(u).add(v);
            tree.get(v).add(u);
        }

        visited[r] = true;
        dfs(r);

        for (int i = 0; i < q; i++) {
            int u = Integer.parseInt(br.readLine());
            bw.write(dp[u] + "\n");
        }

        br.close();
        bw.flush();
        bw.close();
    }

    private static int dfs(int r) {
        int count = 1;
        for (int node : tree.get(r)) {
            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            count += dfs(node);
        }

        return dp[r] = count;
    }
}
