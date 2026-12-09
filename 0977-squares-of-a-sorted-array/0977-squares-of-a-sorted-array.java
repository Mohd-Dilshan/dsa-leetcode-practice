class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int left =0;
        int right = n-1;
        int [] arr = new int [n];
        int idx = n - 1;
        while(left<= right) {
            int leftS = nums[left] * nums[left];
            int rightS = nums[right] * nums[right];
            
            if(leftS > rightS) {
                arr[idx] = leftS;
                left++;
            } else {
                arr[idx] = rightS;
                right--;
            }
            idx--;
        }
        return arr;
    }
}