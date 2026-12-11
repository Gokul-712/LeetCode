class Solution {
    public boolean makeEqual(String[] words) {
        int arr[] = new int[26];
        for(int i=0;i<words.length;i++)
        {
            for(char c : words[i].toCharArray())
            {
                arr[c-'a']+=1;
            }
        }
        for(int val : arr)
        {
            if(val%words.length !=0)
            {
                return false;
            }
        }
        return true;
    }
}

// Time Complexity : O(k) where k is the total number of characters in all words combined
// Space Complexity : O(1) since the size of the array is constant (26 letters in the alphabet)