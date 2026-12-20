class Solution {
    public int findPivot(int [] nums, int n) {
        int l = 0, r= n-1;
        while(l < r) {
            int mid = l + (r-l)/2;
            if(nums[mid] > nums[r] ) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return r;
    }
    public int binarySearch(int l ,int r , int [] nums, int target ) {
        int idx = -1;
        while(l <= r) {
            int mid = l + (r-l)/2;
            if(nums[mid] == target) {
                idx = mid;
                break;
            }else if (nums[mid] < target){
                l = mid +1;
            } else {
                r = mid-1;
            }
        }
        return idx;
    }
    public int search(int[] nums, int target) {
        int n = nums.length;
        int pivotIndex = findPivot(nums, n);

        //left side of the pivot index
        int idx = binarySearch(0, pivotIndex-1, nums, target);

        if (idx != -1) return idx;

        idx = binarySearch(pivotIndex, n-1, nums, target); // right side including pivot index

        return idx;
    }
}