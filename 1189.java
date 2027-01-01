class Solution {
    public int maxNumberOfBalloons(String text) {
        int arr[] = new int[26];
        for(int i=0;i<text.length();i++)
        {
            arr[text.charAt(i)-'a']++;
        }
        return Math.min(arr['b'-'a'],Math.min(Math.min(arr['a'-'a'],arr['n'-'a']),Math.min(arr['l'-'a']/2,arr['o'-'a']/2)));
    }
}

// Time Complexity: O(n), where n is the length of the input string. The algorithm iterates through the string exactly once to count the frequency of each character.

// Space Complexity: O(1). Although an array of size 26 is used, its size is constant and does not scale with the input size.
