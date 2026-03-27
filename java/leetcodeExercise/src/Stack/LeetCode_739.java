package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class LeetCode_739 {
    public int[] dailyTemps(int[] temps) {
        int n = temps.length;
        int[] ans = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && temps[i] > temps[stack.peek()]) {
                int idx = stack.pop();
                ans[idx] = i - idx;
            }
            stack.push(i);
        }

        return ans;
    }

}
