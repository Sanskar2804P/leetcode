class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
         int left = 0;
        for (int right = 0; right < s.length(); right++) {
            if (s.substring(left, right).indexOf(s.charAt(right)) != -1) {
                left = left + s.substring(left, right)
                .indexOf(s.charAt(right)) + 1;
            }
         max = Math.max(max, right - left + 1);
        }
        return max;
    }
}