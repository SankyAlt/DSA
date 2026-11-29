class Solution {
    public int[] transformArray(int[] nums) {
        int[] ans = new int[nums.length];
        int count = 0;

        for (int num : nums) {
            if (num % 2 == 0) {
                count++;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            ans[i] = (i < count) ? 0 : 1;
        }

        return ans;
    }
}
