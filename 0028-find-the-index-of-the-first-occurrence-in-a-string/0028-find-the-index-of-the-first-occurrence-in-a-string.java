class Solution {
    public int strStr(String haystack, String needle) {
        int n=haystack.length();
        if(haystack.contains(needle))
        {
            return haystack.indexOf(needle);

        }
        return -1;
    }
}