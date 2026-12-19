class Solution {
    public int lengthOfLastWord(String s) {
     String trimmed = s.trim();
     int n= trimmed.length()-1;
     int c=0;
    int lastSpace = trimmed.lastIndexOf(' '); 

     for(int i=n;i>lastSpace;i--)
     { 
          c=c+1;
          
     }
     return c;
    }
}