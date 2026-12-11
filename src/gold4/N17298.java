package gold4;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Stack;
import java.util.StringTokenizer;

// 오큰수
public class N17298 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int n;
    static Stack<Integer> stack = new Stack<>();
    static int[] answer;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        n = Integer.parseInt(br.readLine()); // 수열의 크기
        StringTokenizer st = new StringTokenizer(br.readLine());
        answer = new int[n];
        for (int i = 0; i < n; i++) {
            answer[i] = Integer.parseInt(st.nextToken());
        }
        br.close();

        loop:
        for (int i = 0; i < n; i++) {
            int cur = answer[i];
            if (stack.isEmpty()) {
                stack.push(i);
                continue;
            }

            while (!stack.isEmpty()) {
                int idx = stack.peek();
                int peek = answer[idx];
                if (cur > peek) {
                    answer[idx] = cur;
                    stack.pop();
                    continue;
                }

                stack.push(i);
                continue loop;
            }

            stack.push(i);
        }

        while (!stack.isEmpty()) {
            answer[stack.pop()] = -1;
        }

        for (int num : answer) {
            bw.write(num + " ");
        }

        bw.flush();
        bw.close();
    }
}
