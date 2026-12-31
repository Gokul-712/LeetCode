import java.util.*;

class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] arr = s.trim().split("\\s+");
        if(pattern.length() != arr.length)
        {
            return false;
        }
        HashMap<Character, String> map1 = new HashMap<>();
        HashMap<String, Character> map2 = new HashMap<>();
        for(int i = 0; i < pattern.length(); i++) 
        {
            char ch = pattern.charAt(i);
            String word = arr[i];
            if(map1.containsKey(ch) && !map1.get(ch).equals(word)){
                return false;
            }
            if(map2.containsKey(word) && !map2.get(word).equals(ch)){
                return false;
            }
            map1.put(ch, word);
            map2.put(word, ch);
        }
        return true;
    }
}

// Time Complexity: O(N)
// Where N is the number of characters in the input string s (or the number of words in the pattern). The algorithm performs a single pass through the pattern and the split array of words. Splitting the string takes O(N) time, and each HashMap operation (put/get) takes O(1) on average.

// Space Complexity: O(M)
// Where M is the number of unique words in s and unique characters in pattern. In the worst case, the two HashMaps will store every word and character from the input. Therefore, the space required scales linearly with the size of the input.