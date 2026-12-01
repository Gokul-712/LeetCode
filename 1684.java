class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        boolean[] arr = new boolean[26];
        int count=0;
        for(char c : allowed.toCharArray())
        {
            arr[c-'a'] = true;
        }
        for(String word : words)
        {
            boolean consistent=true;
            for(char c : word.toCharArray())
            {
                if(!arr[c-'a'])
                {
                    consistent = false;
                    break;
                }
            }
            if(consistent)
            {
                count++;
            }
        }
        return count;
    }
}

// Time Complexity = O(A + C) where A is length of allowed and C is total number of characters in all words;
// Space Complexity = O(1);