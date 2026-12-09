package gold3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

// 인하니카 공화국
public class N12784 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int t, n, m;
    static List<List<int[]>> tree;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        t = Integer.parseInt(br.readLine()); // 테스트 케이스의 수

        for (int i = 0; i < t; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken()); // 섬의 수
            m = Integer.parseInt(st.nextToken()); // 다리의 수

            if (n == 1) {
                bw.write(0 + "\n");
                br.close();
                bw.flush();
                bw.close();
                return;
            }

            tree = new ArrayList<>();
            for (int j = 0; j <= n; j++) {
                tree.add(new ArrayList<>());
            }

            for (int j = 0; j < n - 1; j++) {
                st = new StringTokenizer(br.readLine());
                int s = Integer.parseInt(st.nextToken());
                int e = Integer.parseInt(st.nextToken());
                int d = Integer.parseInt(st.nextToken());
                tree.get(s).add(new int[]{e, d});
                tree.get(e).add(new int[]{s, d});
            }

            int answer = dfs(1, -1, Integer.MAX_VALUE);

            bw.write(answer + "\n");
        }

        br.close();
        bw.flush();
        bw.close();
    }

    private static int dfs(int s, int parent, int bomb) {
        int result = 0;
        for (int[] next : tree.get(s)) {
            int nextNode = next[0];
            int cost = next[1];
            if (nextNode != parent) {
                result += dfs(nextNode, s, cost);
            }
        }

        if (result == 0) {
            return bomb;
        }

        return Math.min(result, bomb);
    }
}
