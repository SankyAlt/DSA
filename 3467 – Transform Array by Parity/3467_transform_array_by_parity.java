
class Solution {
    public int[] transformArray(int[] nums) {

        int[] result = new int[nums.length];

        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                count++;
            }
        }

        for (int i = count; i < nums.length; i++) {
            result[i] = 1;
        }

        return result;
    }
}
