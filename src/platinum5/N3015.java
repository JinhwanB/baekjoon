package platinum5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Stack;

// 오아시스 재결합
public class N3015 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int n;
    static int[] arr;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        n = Integer.parseInt(br.readLine()); // 기다리고 있는 사람의 수
        arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        br.close();

        long result = 0;
        Stack<int[]> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && stack.peek()[0] < arr[i]) {
                result += stack.pop()[1];
            }

            if (stack.isEmpty()) {
                stack.push(new int[]{arr[i], 1});
                continue;
            }

            if (stack.peek()[0] > arr[i]) {
                result++;
                stack.push(new int[]{arr[i], 1});
                continue;
            }

            result += stack.peek()[1]++;
            if (stack.size() > 1) {
                result++; // 현재와 peek이 같은 경우 큰 키 한명까지 더 볼 수 있음
            }
        }

        bw.write(result + "");
        bw.flush();
        bw.close();
    }
}
