class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] arr = new int[101];

        for(int[] log : logs) {
            arr[log[0] - 1950]++;
            arr[log[1] - 1950]--;
        }

        int max = 0;
        int population = 0;
        int year = 1950;

        for(int i = 0; i < 101; i++) {
            population += arr[i];

            if(population > max) {
                max = population;
                year = i + 1950;
            }
        }

        return year;
    }
}

//Time Complexity: O(N), where N is the number of logs. The algorithm iterates through the logs once to populate the difference array and then performs a single pass through the fixed-size array of 101 elements.
// Space Complexity: O(1). The space used is for an integer array of constant size (101), which does not grow with the input size N.