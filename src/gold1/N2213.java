package gold1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.StringTokenizer;

// 트리의 독립집합
public class N2213 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int[] cost;
    static List<List<Integer>> tree = new ArrayList<>();
    static int[][] dp;
    static List<Integer> arr = new ArrayList<>();
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine()); // 정점의 수
        cost = new int[n + 1];
        dp = new int[n + 1][2];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= n; i++) {
            cost[i] = Integer.parseInt(st.nextToken());
        }

        for (int i = 0; i <= n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            tree.get(s).add(e);
            tree.get(e).add(s);
        }
        br.close();

        visited = new boolean[n + 1];
        dfs(1);

        if (dp[1][1] > dp[1][0]) {
            bw.write(dp[1][1] + "\n");
            peek(1, 1);
        } else {
            bw.write(dp[1][0] + "\n");
            peek(1, 0);
        }

        arr.sort(Comparator.comparingInt(x -> x));
        for (Integer i : arr) {
            bw.write(i + " ");
        }

        bw.flush();
        bw.close();
    }

    private static void dfs(int n) {
        int childCnt = tree.get(n).size();

        if (childCnt == 0) {
            return;
        }

        dp[n][0] = 0;
        dp[n][1] = cost[n];
        visited[n] = true;

        for (Integer next : tree.get(n)) {
            if (!visited[next]) {
                dfs(next);

                dp[n][0] += Math.max(dp[next][0], dp[next][1]);
                dp[n][1] += dp[next][0];
            }
        }

        visited[n] = false;
    }

    private static void peek(int s, int select) {
        visited[s] = true;
        if (select == 1) {
            arr.add(s);
            for (Integer next : tree.get(s)) {
                if (!visited[next]) {
                    peek(next, 0);
                }
            }

            return;
        }

        for (Integer next : tree.get(s)) {
            if (!visited[next]) {
                if (dp[next][1] > dp[next][0]) {
                    peek(next, 1);
                } else {
                    peek(next, 0);
                }
            }
        }
    }
}
