package platinum5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.StringTokenizer;

// 박스 안의 열쇠
public class N1413 {

    static BufferedReader br;
    static BufferedWriter bw;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()); // 박스와 열쇠의 개수
        int m = Integer.parseInt(st.nextToken()); // 폭탄의 개수
        br.close();

        if (n == m) {
            bw.write("1/1");
            bw.flush();
            bw.close();
            return;
        }

        BigInteger[][] dp = new BigInteger[n + 1][m + 1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], BigInteger.ZERO);
        }

        dp[0][0] = BigInteger.ONE;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                dp[i][j] = dp[i - 1][j - 1].add(dp[i - 1][j].multiply(BigInteger.valueOf(i - 1)));
            }
        }

        BigInteger numerator = BigInteger.ZERO; // 분자
        for (int i = 1; i <= m; i++) {
            numerator = numerator.add(dp[n][i]);
        }

        BigInteger denominator = BigInteger.ONE; // 분모
        for (int i = 1; i <= n; i++) {
            denominator = denominator.multiply(BigInteger.valueOf(i));
        }

        BigInteger gcd = numerator.gcd(denominator);

        bw.write(numerator.divide(gcd) + "/" + denominator.divide(gcd));
        bw.flush();
        bw.close();
    }
}
