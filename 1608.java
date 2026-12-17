class Solution {
    public int specialArray(int[] nums) {
        for(int j=0;j<=nums.length;j++)
        {
            int count=0;
            for(int i=0;i<nums.length;i++)
            {
                if(nums[i]>=j)
                {
                   count++;
                }
            }
            if(j==count)
            {
                return j;
            }
        }
        return -1;
    }
}

// Time Complexity : O(n^2) where n is the length of the array nums
// Space Complexity : O(1) since we are not using any additional data structure