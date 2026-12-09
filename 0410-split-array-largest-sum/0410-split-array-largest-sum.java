class Solution {
    public int f(int []nums, int mid ){
        int count = 1;
        int sum =0;
        for(int i =0; i<nums.length; i++) {
            if((sum + nums[i] ) > mid) {
                count++;
                sum = nums[i];
            } else {
                sum+= nums[i];
            }
        }
        return count;
    }
    public int splitArray(int[] nums, int k) {
        int lo = 0;
        int hi = 0;
        for(int i = 0; i<nums.length; i++) {
            lo = Math.max(lo, nums[i]);
            hi+= nums[i];
        }
         int ans = 0;
        while(lo<=hi) {
            int mid = lo +(hi - lo) /2;
            if(f(nums, mid) > k) {
                lo = mid+1;
            } else {
                ans = mid;
                hi = mid-1;
            }
        }
        return ans;
    }
}