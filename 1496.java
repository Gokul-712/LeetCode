import java.util.*;
class Solution {
    public boolean isPathCrossing(String path) {
        HashSet<String> set = new HashSet<>();
        int x=0;
        int y=0;
        set.add("0,0");
        for(int i=0;i<path.length();i++)
        {
            String news ="";
            if(path.charAt(i)=='N')
            {
                x++;
            }
            else if(path.charAt(i)=='E')
            {
                y++;
            }
            else if(path.charAt(i)=='W')
            {
                y--;
            }
            else if(path.charAt(i)=='S')
            {
                x--;
            }
            news+=(String.valueOf(x));
            news+=",";
            news+=(String.valueOf(y));
            if(set.contains(news))
            {
                return true;
            }
            else
            {
                set.add(news);
            }
        }
        return false;
    }
}

// Time Complexity = O(N)
// Space Complexity = O(N)