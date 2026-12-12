// class Solution {
//     public int search(int[] nums, int target) {
//         int low  = 0; 
//         int high = nums.length-1;
//         while(low<=high) {
//             int mid = low + (high-low)/2;
//             if(nums[mid] == target) {
//                 return mid;
//             } else if ( nums[mid]< target) {
//                 low = mid+1;
//             } else {
//                 high = mid-1;
//             }
//         }
//         return -1;
//     }
// }

class Solution {
    public int findTarget(int [] nums, int target,int left, int right) {
        if(left > right) return -1;
        int mid = left + (right-left)/2;
        if(nums[mid] == target) {
            return mid;
        } else if (target < nums[mid]) {
            return findTarget(nums, target, left, mid-1);
        } else {
            return findTarget(nums, target, mid + 1, right);
        }
    }
    public int search(int[] nums, int target) {
        return findTarget(nums,target, 0, nums.length-1);
    }
}

