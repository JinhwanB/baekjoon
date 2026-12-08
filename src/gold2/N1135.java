package gold2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.StringTokenizer;

// 뉴스 전하기
public class N1135 {

    static List<List<Integer>> tree = new ArrayList<>();
    static int[] dp;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int n = Integer.parseInt(br.readLine()); // 직원의 수

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
            int parent = Integer.parseInt(st.nextToken());
            if (parent == -1) {
                continue;
            }

            tree.get(parent).add(i);
        }
        br.close();

        dp = new int[n];
        bw.write(dfs(0) + "");
        bw.flush();
        bw.close();
    }

    private static int dfs(int n) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((o1, o2) -> o2[1] - o1[1]);
        int max = 0;
        int count = 0;

        for (Integer next : tree.get(n)) {
            dp[next] = dfs(next);
            pq.add(new int[]{next, dp[next]});
        }

        while (!pq.isEmpty()) {
            int[] node = pq.poll();
            count++;
            max = Math.max(max, node[1] + count);
        }

        return max;
    }
}
