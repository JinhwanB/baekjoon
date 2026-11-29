package gold4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

// 괄호
public class N10422 {

    static final long MOD = 1000000007;

    static BufferedReader br;
    static BufferedWriter bw;
    static long[] dp = new long[2501];

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        int t = Integer.parseInt(br.readLine()); // 테스트케이스의 개수

        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= 2500; i++) {
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - 1 - j];
                dp[i] %= MOD;
            }
        }

        for (int i = 0; i < t; i++) {
            int l = Integer.parseInt(br.readLine()); // 괄호 문자열의 길이
            if (l % 2 != 0) {
                bw.write(0 + "\n");
                continue;
            }

            bw.write(dp[l / 2] + "\n");
        }

        br.close();
        bw.flush();
        bw.close();
    }
}
