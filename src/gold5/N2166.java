package gold5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

// 다각형의 면적
public class N2166 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int n;
    static int[][] arr;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        n = Integer.parseInt(br.readLine()); // 다각형을 이루는 점의 수
        arr = new int[n][2];

        for (int i = 0; i < n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }
        br.close();

        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += (double) arr[i][0] * arr[(i + 1) % n][1];
            sum -= (double) arr[i][1] * arr[(i + 1) % n][0];
        }

        bw.write(String.format("%.1f", Math.abs(sum / 2)));
        bw.flush();
        bw.close();
    }
}
