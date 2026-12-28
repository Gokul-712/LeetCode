import java.util.*;
class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] sorted = arr.clone();
        Arrays.sort(sorted);
        HashMap<Integer, Integer> map = new HashMap<>();
        int rank = 1;
        for(int i = 0; i < sorted.length; i++) {
            if(!map.containsKey(sorted[i])) {
                map.put(sorted[i], rank);
                rank++;
            }
        }
        int[] result = new int[arr.length];
        for(int i = 0; i < arr.length; i++) {
            result[i] = map.get(arr[i]);
        }
        return result;
    }
}

// Time Complexity: O(N log N)
// The dominant factor is the sorting of the cloned array, which takes O(N log N) time, where N is the number of elements in the input array. The subsequent loops for populating the HashMap and building the result array both run in O(N) time. Therefore, the overall complexity is O(N log N).

// Space Complexity: O(N)
// The algorithm uses extra space for three structures: a cloned array of size N, a HashMap that stores up to N unique elements, and a result array of size N. All of these scale linearly with the input size, resulting in O(N) space complexity.