package gold3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

// 내 이진트리를 돌려줘!!!
public class N18132 {

    static final int MOD = 1_000_000_007;

    static BufferedReader br;
    static BufferedWriter bw;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int t = Integer.parseInt(br.readLine()); // 테스트케이스의 수
        long[] dp = new long[5002];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= 5001; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] = (dp[i] + dp[j] * dp[i - j - 1]) % MOD;
            }
        }

        for (int i = 0; i < t; i++) {
            int e = Integer.parseInt(br.readLine()); // 간선의 수
            bw.write(dp[e + 1] + "\n");
        }

        br.close();
        bw.flush();
        bw.close();
    }
}
