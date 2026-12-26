import java.util.ArrayList;
import java.util.List;

/**
 * Description: https://leetcode.com/problems/toggle-light-bulbs/
 */

public class ToggleLightBulbs {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] b = new boolean[101];
        for (int bulb : bulbs) {
            b[bulb] = !b[bulb];
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (b[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}
