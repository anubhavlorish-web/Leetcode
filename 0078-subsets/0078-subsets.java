class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int totalsub= 1 << n; //2^n
        List<List<Integer>> result = new ArrayList<>();

        for (int num = 0; num < totalsub; num++) {
            List<Integer> sub = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                if ((num & (1 << i)) != 0) {
                    sub.add(nums[i]);
                }
            }
            result.add(sub);
        }
        return result;
    }
}