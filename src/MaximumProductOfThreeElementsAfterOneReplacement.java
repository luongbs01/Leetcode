/**
 * Description: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/description/
 */

public class MaximumProductOfThreeElementsAfterOneReplacement {

    public long maxProduct(int[] nums) {
        int a = 0, b = 0;
        for (int i : nums) {
            if (Math.abs(i) >= a) {
                b = a;
                a = Math.abs(i);
            } else if (Math.abs(i) > b) {
                b = Math.abs(i);
            }
        }
        return 10_000L* a * b;
    }
}
