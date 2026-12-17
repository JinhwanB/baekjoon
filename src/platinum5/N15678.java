package platinum5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

// 연세워터파크
public class N15678 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int n, d;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken()); // 징검다리의 수
        d = Integer.parseInt(st.nextToken());

        Deque<long[]> dq = new ArrayDeque<>();
        st = new StringTokenizer(br.readLine());
        br.close();
        long result = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            long num = Long.parseLong(st.nextToken());
            while (!dq.isEmpty() && dq.getLast()[0] < i - d) {
                dq.pollLast();
            }

            if (dq.isEmpty()) {
                dq.offer(new long[]{i, num});
                continue;
            }

            if (dq.peekLast()[1] <= num + dq.peekLast()[1]) {
                dq.offer(new long[]{i, num + dq.peekLast()[1]});
            } else {
                while (dq.size() > 1 && dq.peekFirst()[1] <= dq.peekLast()[1] + num) {
                    dq.pollFirst();
                }

                dq.addFirst(new long[]{i, num + dq.getLast()[1]});
            }

            if (dq.getLast()[1] < num) {
                dq.addLast(new long[]{i, num});
            }

            result = Math.max(result, dq.getLast()[1]);
        }

        bw.write(result + "");
        bw.flush();
        bw.close();
    }
}
