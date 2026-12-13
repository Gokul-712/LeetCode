class Solution {
    public int firstUniqChar(String s) {
        int [] arr = new int[26];
        for(int i=0;i<s.length();i++)
        {
            arr[s.charAt(i)-'a']++;
        }
        for(int i=0;i<s.length();i++)
        {
            if(arr[s.charAt(i)-'a']==1)
            {
                return i;
            }
        }
        return -1;
    }
}

// Time Complexity : O(n) where n is the length of the string s
// Space Complexity : O(1) since the size of the array is constant (26 lowercase letters)