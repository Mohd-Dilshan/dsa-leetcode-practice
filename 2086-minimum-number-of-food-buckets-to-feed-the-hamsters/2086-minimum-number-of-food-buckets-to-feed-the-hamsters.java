class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int count = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    // Place bucket on right
                    count++;
                    i += 3;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    // Place bucket on left
                    count++;
                    i++;
                } else {
                    // No space for bucket
                    return -1;
                }
            } else {
                i++;
            }
        }
        return count;
    }
}