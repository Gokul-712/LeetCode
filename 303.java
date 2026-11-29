class NumArray {

    int [] prefix;
    public NumArray(int[] nums) {
        prefix=new int[nums.length+1];
        for(int i=0;i<nums.length;i++)
        {
            prefix[i+1]=prefix[i]+nums[i];
        }
    }
    public int sumRange(int left, int right) {
     return prefix[right+1]-prefix[left];   
    }
    
}
// Time Complexity: O(n) where n is the length of the input array. This is because we are iterating through the array once to populate the prefix sum array.
// Space Complexity: O(n) where n is the length of the input array. This is
/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */