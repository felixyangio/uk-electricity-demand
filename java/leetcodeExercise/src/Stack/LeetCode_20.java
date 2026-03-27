package Stack;

import java.util.ArrayDeque;
import java.util.Deque;

public class LeetCode_20 {
    public boolean isValidParentheses(String s){
        Deque<Character> stack = new ArrayDeque<>();
        for(char c : s.toCharArray()){
            if(c == '(' || c == '[' || c == '{'){
                stack.push(c);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                if (c == ')' && top != '('){
                    return false;
                }
                if (c == '}' && top != '['){
                    return false;
                }
                if (c == '}' && top != '}'){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
