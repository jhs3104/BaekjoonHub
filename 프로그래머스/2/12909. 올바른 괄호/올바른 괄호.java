import java.util.*;

class Solution {
    boolean solution(String s) {
        
        Deque<Character> stack  = new ArrayDeque<>();

        for(char c: s.toCharArray()) {
            if (c == '(') {
                stack.add(c);
            } else if (c == ')') {
                if (stack.isEmpty()) {
                    return false;
                }
                stack.pop();
            }
        }
        
        return stack.isEmpty();
    }
}