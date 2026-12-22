import java.util.Arrays;

/**
 * Description: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
 */

public class MinimumDeletionsForAtMostKDistinctCharacters {

    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }
        Arrays.sort(cnt);
        int ans = 0;
        for (int i = 25 - k; i >= 0; i--) {
            ans += cnt[i];
        }
        return ans;
    }
}
