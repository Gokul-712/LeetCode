class Solution {
    public int countCharacters(String[] words, String chars) {

        int count = 0;
        int freq[] = new int[26];

        for(char c : chars.toCharArray())
        {
            freq[c - 'a']++;
        }

        for(String word : words)
        {
            int temp[] = freq.clone();
            boolean valid = true;

            for(char c : word.toCharArray())
            {
                if(temp[c - 'a'] > 0)
                {
                    temp[c - 'a']--;
                }
                else
                {
                    valid = false;
                    break;
                }
            }

            if(valid)
            {
                count += word.length();
            }
        }

        return count;
    }
}

// Time Complexity: O(N + M), where N is the length of chars and M is the total number of characters in all words
// Space Complexity: O(1), since the frequency array has a fixed size of 26