/**
 * Description: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/description/
 */

public class CheckIfStringIsAPrefixOfArray {

    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        for (String word : words) {
            for (char c : word.toCharArray()) {
                if (idx >= s.length() || c == s.charAt(idx)) {
                    idx++;
                } else {
                    return false;
                }
            }
            if (idx == s.length()) {
                return true;
            }
        }
        return false;
    }
}
