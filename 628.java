import java.util.*;
class Solution {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int prod2=nums[0]*nums[1]*nums[nums.length-1];
        int prod=nums[nums.length-3]*nums[nums.length-2]*nums[nums.length-1];
        return Math.max(prod2,prod);
    }
}

//Time Complexity: O(n log n) The time complexity is dominated by the Arrays.sort() method, which uses a Dual-Pivot Quicksort algorithm for primitives, resulting in O(n log n) time. The subsequent arithmetic operations and comparisons are O(1).
// Space Complexity: O(log n) or O(1) The space complexity depends on the implementation of the sorting algorithm. Dual-Pivot Quicksort typically requires O(log n) space for the recursion stack. No additional significant data structures are used.