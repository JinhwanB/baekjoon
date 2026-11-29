package gold3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

// 선물 전달
public class N1947 {

    static final long MOD = 1000000000;

    static BufferedReader br;
    static BufferedWriter bw;
    static long[] dp = new long[1000001];

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));

        dp[0] = 0;
        dp[1] = 0;
        dp[2] = 1;

        for (int i = 3; i <= 1000000; i++) {
            dp[i] = (i - 1) * (dp[i - 2] + dp[i - 1]);
            dp[i] %= MOD;
        }

        int n = Integer.parseInt(br.readLine()); // 학생의 수
        br.close();
        bw.write(dp[n] + "");
        bw.flush();
        bw.close();
    }
}
