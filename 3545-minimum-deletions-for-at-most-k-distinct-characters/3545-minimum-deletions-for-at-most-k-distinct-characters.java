class Solution {
    public int minDeletion(String s, int k) {
        int [] freq = new int[26];

        for(char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }
        //sort the freq count
        Arrays.sort(freq);
        
        int deletions = 0;
        for(int i = 0; i<26-k; i++) {
            deletions += freq[i];
        }
        return deletions;
    }
}