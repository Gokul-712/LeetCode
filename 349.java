import java.util.*;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        Vector<Integer> arr = new Vector<>();
        for(int i=0;i<nums1.length;i++)
        {
            if(!(set.contains(nums1[i])))
            {
                set.add(nums1[i]);
            }
        }
        for(int i=0;i<nums2.length;i++)
        {
            if(set.contains(nums2[i]))
            {
                arr.add(nums2[i]);
                set.remove(nums2[i]);
            }
        }
        int [] ans = new int[arr.size()];
        for(int i=0;i<arr.size();i++)
        {
            ans[i]=arr.get(i);
        }
        return ans;
    }
}

// Time Complexity : O(n+m) where n is the length of the array nums1 and m is the length of the array nums2
// Space Complexity : O(n) since we are using an additional HashSet of size n