import java.util.*;
class Solution {
    public int[] numberOfPairs(int[] nums) {
        int pairs =0;
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            if(set.contains(nums[i]))
            {
                pairs++;
                set.remove(nums[i]);
            }
            else
            {
                set.add(nums[i]);
            }
        }
        return new int[]{pairs,set.size()};
    }
}

//Time Complexity : O(n) where n is the length of nums
//Space Complexity : O(n) since we are using a HashSet to store the unique elements