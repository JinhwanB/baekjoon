package gold3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Stack;
import java.util.StringTokenizer;

// 오등큰수
public class N17299 {

    static BufferedReader br;
    static BufferedWriter bw;
    static int n;
    static int[] cnt = new int[1000001];
    static int[] arr;

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));
        bw = new BufferedWriter(new OutputStreamWriter(System.out));
        n = Integer.parseInt(br.readLine()); // 수열의 크기
        arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(st.nextToken());
            arr[i] = num;
            cnt[num]++;
        }

        br.close();

        Stack<Integer> stack = new Stack<>();
        loop:
        for (int i = 0; i < n; i++) {
            if (stack.isEmpty()) {
                stack.push(i);
                continue;
            }

            while (!stack.isEmpty()) {
                int cur = arr[i];
                int peek = stack.peek();
                if (cnt[cur] > cnt[arr[peek]]) {
                    arr[peek] = cur;
                    stack.pop();
                    continue;
                }

                stack.push(i);
                continue loop;
            }

            stack.push(i);
        }

        while (!stack.isEmpty()) {
            int pop = stack.pop();
            arr[pop] = -1;
        }

        for (int val : arr) {
            bw.write(val + " ");
        }

        bw.flush();
        bw.close();
    }
}
