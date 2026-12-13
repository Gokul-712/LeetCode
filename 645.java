class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int[] count = new int[n + 1];

        int duplicate = 0;
        int missing = 0;

        for (int num : nums) {
            count[num]++;
        }

        for (int i = 1; i <= n; i++) {
            if (count[i] == 2)
                duplicate = i;
            else if (count[i] == 0)
                missing = i;
        }

        return new int[]{duplicate, missing};
    }
}

// Time Complexity : O(n) where n is the length of the array nums
// Space Complexity : O(n) since we are using an additional array of size n+1