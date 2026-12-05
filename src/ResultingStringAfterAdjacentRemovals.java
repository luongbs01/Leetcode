import java.util.Stack;

/**
 * Description: https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 */

public class ResultingStringAfterAdjacentRemovals {

    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            boolean added = false;
            if (!stack.empty()
                    && (Math.abs(c - stack.peek()) % 26 == 1
                    || Math.abs(c - stack.peek()) % 26 == 25)) {
                stack.pop();
                added = true;
            }
            if (!added) {
                stack.push(c);
            }
        }
        StringBuilder ans = new StringBuilder();
        while (!stack.empty()) {
            ans.append(stack.pop());
        }
        return ans.reverse().toString();
    }
}
