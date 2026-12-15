class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int cir =0;
        int sq =0;
        for(int i : students)
        {
            if(i==0)
            {
                cir++;
            }
            else
            {
                sq++;
            }
        }
        for(int s:sandwiches)
        {
            if(s==0 && cir>0)
            {
                cir--;
            }
            else if(s==1 && sq>0)
            {
                sq--;
            }
            else
            {
                break;
            }
        }
        return sq+cir;
    }
}

// Time Complexity : O(n) where n is the length of the array sandwiches
// Space Complexity : O(1) since we are not using any additional data structure