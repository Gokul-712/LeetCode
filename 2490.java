class Solution {
    public boolean isCircularSentence(String sentence) {
        int n = sentence.length();
        for(int i=0;i<n;i++)
        {
            if(sentence.charAt(i)==' ')
            {
                if(!(sentence.charAt(i-1)==sentence.charAt(i+1))){
                    return false;
                }
            }
        }
        return sentence.charAt(0)==sentence.charAt(n-1);
    }
}
// Time Complexity = O(N)
// Space Complexity = O(1)