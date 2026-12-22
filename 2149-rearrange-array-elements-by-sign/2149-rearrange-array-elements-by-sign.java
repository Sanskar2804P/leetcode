class Solution {
    public int[] rearrangeArray(int[] nums) {
         int[] n=new int[nums.length];
         int pi=0;
         int ni=1;
         for(int i=0;i<nums.length;i++)
         {
            if(nums[i]>0)
            {
                n[pi]=nums[i];
                pi+=2;
            }
            if(nums[i]<0)
            {
                n[ni]=nums[i];
                ni+=2;
            }
         }
        return n;
    }
}