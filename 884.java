import java.util.*;
class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        List<String> list = new ArrayList<>();
        HashMap<String,Integer> map = new HashMap<>();
        for(String words : s1.split(" "))
        {
            map.put(words,map.getOrDefault(words,0)+1);
        }
        for(String words:s2.split(" "))
        {
            map.put(words,map.getOrDefault(words,0)+1);
        }
        for(String word : map.keySet())
        {
            if(map.get(word)==1)
            {
                list.add(word);
            }
        }
        return list.toArray(new String[0]);
    }
}

//Time Complexity : O(M + N) Where M is the number of characters in s1 and N is the number of characters in s2. The algorithm traverses each string once to split it into words and once more to populate the HashMap. The final iteration over the HashMap keys is proportional to the total number of unique words, which is at most (M + N)
//Space Complexity : O(M + N) In the worst case, where every word in both sentences is unique, the HashMap will store every word from both strings. The space required to store these words in the map and the list is proportional to the total number of characters and words provided in the input.