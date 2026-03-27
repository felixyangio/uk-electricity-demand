package Stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class LeetCode_503 {

    public int[] nextGreaterElement(int[] nums){
        Map<Integer, Integer> map = new HashMap<>();
        Deque<Integer> stack = new ArrayDeque<>();

        for (int num : nums){
            while(!stack.isEmpty() && num > stack.peek()){
                map.put(stack.pop(), num);
            }
            stack.push(num);
        }

        while(!stack.isEmpty()){
            map.put(stack.pop(), -1);
        }

        int[] ans = new int[nums.length];
        for (int i = 0; i < nums.length; i++){
            ans[i] = map.get(nums[i]);
        }

        return ans;

    }

}
