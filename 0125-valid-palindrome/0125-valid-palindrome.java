class Solution {
    public boolean isPalindrome(String s) {
         String result = s.replaceAll("[^a-zA-Z0-9]", "");
        result=result.toLowerCase();
        System.out.println(result);

        String reversed = "";

      for (int i = result.length() - 1; i >= 0; i--)
       {
               reversed += result.charAt(i);
       }
       if(result.equals(reversed))
       {
          return true;
       }
          return false;
    }
}