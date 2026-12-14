package platinum5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Stack;

// 히스토그램
public class N1725 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int n;
    static int[] height;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        n = Integer.parseInt(br.readLine()); // 가로 칸의 수
        height = new int[n + 2];
        for (int i = 1; i <= n; i++) {
            height[i] = Integer.parseInt(br.readLine());
        }

        br.close();

        Stack<Integer> stack = new Stack<>();
        int answer = 0;
        stack.push(0);
        for (int i = 1; i <= n + 1; i++) {
            while (!stack.isEmpty()) {
                int peek = stack.peek();
                if (height[peek] <= height[i]) {
                    break;
                }

                stack.pop();
                answer = Math.max(answer, height[peek] * (i - stack.peek() - 1));
            }

            stack.push(i);
        }

        bw.write(answer + "");
        bw.flush();
        bw.close();
    }
}
