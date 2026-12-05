class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        long maxprod = nums[0];
        long minprod = nums[0];
        long result = nums[0];
        for (int i = 1; i < n; i++) {
            long current = nums[i];

            long tempMax = Math.max(current, Math.max(maxprod * current, minprod * current));
            minprod = Math.min(current, Math.min(maxprod * current, minprod * current));
            maxprod = tempMax;

            result = Math.max(result, maxprod);
        }
        return (int)result;
    }
}