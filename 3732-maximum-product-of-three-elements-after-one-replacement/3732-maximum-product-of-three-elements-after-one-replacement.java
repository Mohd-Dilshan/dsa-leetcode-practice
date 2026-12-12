class Solution {
    public long maxProduct(int[] nums) {
        int maxElement = Integer.MIN_VALUE;
        int secondMaxElement = Integer.MIN_VALUE;
        for(int i = 0; i<nums.length ; i++) {
            if(Math.abs(nums[i]) > maxElement) {
                secondMaxElement = maxElement;
                maxElement = Math.abs(nums[i]);
            } else if( Math.abs(nums[i]) > secondMaxElement) {
                secondMaxElement = Math.abs(nums[i]);
            }
        }
        return (long)(1L * maxElement * secondMaxElement * 1e5);
    }
}