class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        int count=0;
        for(int i=0;i<tickets.length;i++)
        {
            if(i<=k)
            {
                count+=Math.min(tickets[i],tickets[k]);
            }
            else
            {
                count+=Math.min(tickets[i],tickets[k]-1);
            }
        }
        return count;
    }
}

// Time Complexity : O(n) where n is the length of the array tickets
// Space Complexity : O(1) since we are not using any additional data structure