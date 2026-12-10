package gold4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

// 트리 노드 합의 최댓값
public class N25515 {

    static BufferedReader br;
    static BufferedWriter bw;
    static List<List<Integer>> tree = new ArrayList<>();
    static int n;
    static long[] dp;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        n = Integer.parseInt(br.readLine()); // 노드의 수

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int p = Integer.parseInt(st.nextToken());
            int q = Integer.parseInt(st.nextToken());
            tree.get(p).add(q);
            tree.get(q).add(p);
        }

        dp = new long[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            dp[i] = Long.parseLong(st.nextToken());
        }
        br.close();

        dfs(0, -1);

        bw.write(dp[0] + "");
        bw.flush();
        bw.close();
    }

    private static void dfs(int s, int p) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((o1, o2) -> o2 - o1);
        long answer = 0;
        for (Integer next : tree.get(s)) {
            if (next != p) {
                pq.add(next);
                dfs(next, s);
            }
        }

        while (!pq.isEmpty()) {
            Integer cur = pq.poll();
            if (answer < dp[cur] + answer) {
                answer += dp[cur];
            }
        }

        dp[s] += answer;
    }
}
