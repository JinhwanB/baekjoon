package platinum5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;
import java.util.StringTokenizer;

// 로스팅하는 엠마도 바리스타입니다
public class N15647 {

    static int n;
    static List<List<int[]>> tree = new ArrayList<>();
    static long[] dp;
    static int[] distance;
    static int[] child;
    static int[] parent;
    static int[] weight;
    static boolean[] visited;
    static List<Integer> order = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        n = Integer.parseInt(br.readLine());

        dp = new long[n + 1];
        distance = new int[n + 1];
        child = new int[n + 1];
        parent = new int[n + 1];
        weight = new int[n + 1];
        visited = new boolean[n + 1];

        Arrays.fill(child, 1);

        for (int i = 0; i <= n; i++) {
            tree.add(new ArrayList<>());
        }

        for (int i = 0; i < n - 1; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            int d = Integer.parseInt(st.nextToken());

            tree.get(u).add(new int[]{v, d});
            tree.get(v).add(new int[]{u, d});
        }

        // 1. DFS를 통해 필요한 정보 수집
        dfs();

        // 2. 서브트리 크기 계산 (역순)
        for (int i = order.size() - 1; i > 0; i--) {
            int nowNode = order.get(i);
            child[parent[nowNode]] += child[nowNode];
        }

        // 3. 리루팅 DP (정방향)
        for (int i = 1; i < order.size(); i++) {
            int nowNode = order.get(i);

            dp[nowNode] = dp[parent[nowNode]]
                + (long) (n - 2 * child[nowNode])
                * weight[nowNode];
        }

        for (int i = 1; i <= n; i++) {
            bw.write(dp[i] + "\n");
        }

        bw.flush();
        bw.close();
        br.close();
    }

    private static void dfs() {
        Deque<Integer> stack = new ArrayDeque<>();

        visited[1] = true;
        stack.push(1);

        while (!stack.isEmpty()) {
            int nowNode = stack.pop();

            order.add(nowNode);
            dp[1] += distance[nowNode];

            for (int[] next : tree.get(nowNode)) {
                int nextNode = next[0];
                int nextDis = next[1];

                if (!visited[nextNode]) {
                    visited[nextNode] = true;

                    parent[nextNode] = nowNode;
                    weight[nextNode] = nextDis;

                    distance[nextNode] =
                        distance[nowNode] + nextDis;

                    stack.push(nextNode);
                }
            }
        }
    }
}
