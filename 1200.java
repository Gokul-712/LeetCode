import java.util.*;
class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> list = new ArrayList<>();
        int diff = Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++)
        {
            int d = arr[i]-arr[i-1];
            if(d<diff)
            {
                diff=d;
                list.clear();
                list.add(Arrays.asList(arr[i-1],arr[i]));
            }
            else if(d==diff)
            {
                list.add(Arrays.asList(arr[i-1],arr[i]));
            }
        }
        return list;
    }
}

// Time Complexity: O(n log n)
// The dominant factor is the Arrays.sort(arr) method, which uses a Dual-Pivot Quicksort algorithm with a time complexity of O(n log n), where n is the number of elements in the input array. The subsequent single pass through the array to calculate differences takes O(n) time. Therefore, the overall complexity is O(n log n).

// Space Complexity: O(n) or O(log n)
// The space complexity depends on two factors: the space required by the sorting algorithm (typically O(log n) for the recursion stack in Quicksort) and the space used to store the output list. In the worst case, if all adjacent elements have the same minimum difference, the list will store n-1 pairs, resulting in O(n) space. If we exclude the space required for the output list, the auxiliary space complexity is O(log n).