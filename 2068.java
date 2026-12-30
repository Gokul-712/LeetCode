class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        int arr[] = new int[26];
        int arr2[] = new int[26];
        for(int i=0;i<word1.length();i++)
        {
            arr[word1.charAt(i)-'a']++;
            arr2[word2.charAt(i)-'a']++;
        }
        for(int i=0;i<26;i++)
        {
            int diff = Math.abs(arr2[i]-arr[i]);
            if(diff>3)
            {
                return false;
            }
        }
        return true;
    }
}

//Time Complexity: O(N)
// The algorithm iterates through the input strings once to populate the frequency arrays, where N is the length of the strings. It then performs a constant-time loop of 26 iterations to check the differences. Therefore, the complexity scales linearly with the input size.

// Space Complexity: O(1)
// The algorithm uses two integer arrays of fixed size (26), which does not depend on the length of the input strings. Since the extra space used is constant, the complexity is O(1).