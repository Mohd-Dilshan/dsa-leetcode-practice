class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for(int i  =0 ;i<nums.length; i++){
            int min = nums[i];
            int max = nums[i];
            for(int j = i; j<nums.length;j++) {
               int current  = nums[j];
               min = Math.min(min,current);
               max = Math.max(max,current);
               int range = max-min;
               sum+=range; 
            }
        }
        return sum;
    }
}