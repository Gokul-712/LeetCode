class Solution {
    public int maxProductDifference(int[] nums) {
    int l1=Integer.MIN_VALUE;
    int l2=Integer.MIN_VALUE;
    int s1=Integer.MAX_VALUE;
    int s2=Integer.MAX_VALUE;
       for(int i=0;i<nums.length;i++)
       {
            if(nums[i]>=l1)
            {
                l2=l1;
                l1=nums[i];
            }
            else if(nums[i]>=l2)
            {
                l2=nums[i];
            }
            if(nums[i]<=s1)
            {
                s2=s1;
                s1=nums[i];
            }
            else if(nums[i]<s2)
            {
                s2=nums[i];
            }
       }
       return l1*l2 - s1*s2;
    }
}

// Time Complexity = O(N)
// Space Complexity = O(1)