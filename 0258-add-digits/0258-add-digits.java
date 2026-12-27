class Solution {
    public int addDigits(int num) {
        while(num >= 10) {
            String str = String.valueOf(num);
            char[] n = str.toCharArray();
            int sum = 0;
            for(int i = 0; i < n.length; i++) {
                sum = sum + Character.getNumericValue(n[i]);
            }
            num = sum;
        }
        return num;
    }
}