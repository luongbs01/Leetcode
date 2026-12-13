/**
 * Description: https://leetcode.com/problems/replace-all-digits-with-characters/
 */

public class ReplaceAllDigitsWithCharacters {

    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();
        char lastChar = 'a';
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                ans.append(c);
                lastChar = c;
            } else {
                ans.append((char) (lastChar + c - '0'));
            }
        }
        return ans.toString();
    }
}
