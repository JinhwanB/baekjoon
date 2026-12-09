package gold3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

// 이진 트리
public class N13325 {

    static int[] cost;
    static int k, answer;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        k = Integer.parseInt(br.readLine()); // 포화이진트리의 높이
        int nodeCnt = (int) Math.pow(2, k + 1) - 1;
        cost = new int[nodeCnt + 1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 2; i <= nodeCnt; i++) {
            cost[i] = Integer.parseInt(st.nextToken());
        }
        br.close();

        dfs(1, 0);

        bw.write(answer + "");
        bw.flush();
        bw.close();
    }

    private static int dfs(int s, int h) {
        if (h == k) {
            answer += cost[s];
            return cost[s];
        }

        int left = dfs(s * 2, h + 1);
        int right = dfs(s * 2 + 1, h + 1);

        answer += cost[s] + Math.abs(left - right);
        return cost[s] + Math.max(left, right);
    }
}
