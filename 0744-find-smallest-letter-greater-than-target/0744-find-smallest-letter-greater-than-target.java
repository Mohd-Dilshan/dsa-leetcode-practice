class Solution {
    public char nextGreatestLetter(char[] letters, char target) {
        // int left = 0;
        // int right = letters.length-1;
        // char ans = letters[0];
        // while(left<=right) {
        //     int mid = left+(right-left)/2;
        //     if(letters[mid]<=target) {
        //         left = mid+1;
        //     }else{
        //         ans=letters[mid];
        //         right = mid-1;
        //     }
        // }
        // return ans;


        int n = letters.length;
        int l = 0;
        int r = n-1;
        int position = -1;
        while(l<=r) {
            int mid = l + (r-l) / 2;
            if(letters[mid] > target) {
                position = mid;
                r = mid-1;
            } else {
                l = mid+1;
            }
        }
        if(position == -1) {
            return letters[0];
        }
        return letters[position];
    }
}