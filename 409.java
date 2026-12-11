class Solution {
    public int longestPalindrome(String s) {
        int arr[] = new int[128];
        int count=0;
        for(char c : s.toCharArray())
        {
            arr[c]++;
        }
        for(int i : arr)
        {
            count+=(i/2)*2;
        }
        if(count<s.length())
        {
            count++;
        }
        return count;
    }
}

// Time Complexity : O(n) where n is the length of the string s
// Space Complexity : O(1) since the size of the array is constant (128 ASCII characters)