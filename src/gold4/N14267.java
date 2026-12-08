package gold4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

// 회사 문화 1
public class N14267 {

    static List<List<Integer>> tree = new ArrayList<>();
    static int[] c;
    static int[] dp;
    static boolean[] visited;
    static int N;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken()); // 회사 직원 수
        int m = Integer.parseInt(st.nextToken()); // 칭찬의 수

        for (int i = 0; i <= N; i++) {
            tree.add(new ArrayList<>());
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            int parentNode = Integer.parseInt(st.nextToken());
            if (parentNode == -1) {
                continue;
            }

            tree.get(i).add(parentNode);
            tree.get(parentNode).add(i);
        }

        c = new int[N + 1];
        for (int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int node = Integer.parseInt(st.nextToken());
            int cost = Integer.parseInt(st.nextToken());
            c[node] += cost;
        }
        br.close();

        dp = new int[N + 1];
        visited = new boolean[N + 1];
        dp[1] += c[1];
        dfs(1);

        for (int i = 1; i <= N; i++) {
            bw.write(dp[i] + " ");
        }

        bw.flush();
        bw.close();
    }

    private static void dfs(int n) {
        visited[n] = true;

        for (Integer next : tree.get(n)) {
            if (!visited[next]) {
                dp[next] += (dp[n] + c[next]);
                dfs(next);
            }
        }
    }
}
