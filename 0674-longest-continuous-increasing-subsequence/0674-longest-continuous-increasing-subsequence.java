class Solution {
    public int findLengthOfLCIS(int[] nums) {

        int c = 1;
        int max = 1;

        for (int i = 0; i < nums.length - 1; i++) {

            if (nums[i] < nums[i + 1]) {
                c++;
            }
            else {
                c = 1;
            }

            max = Math.max(max, c);
        }

        return max;
    }
}