package gold1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

// 최솟값 찾기
public class N11003 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int n, l;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        l = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        br.close();
        Deque<int[]> dq = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());
            while (!dq.isEmpty() && dq.peekLast()[0] > num) {
                dq.pollLast();
            }

            dq.offer(new int[]{num, i});
            if (dq.getFirst()[1] < i - (l - 1)) {
                dq.poll();
            }
            bw.write(dq.getFirst()[0] + " ");
        }

        bw.flush();
        bw.close();
    }
}
