// class Solution {
//     public boolean isPrefixString(String s, String[] words) {
//         StringBuilder check = new StringBuilder();
//         for(String word : words) {
//             check.append(word);
//             if(check.toString().equals(s)) return true;
//         }
//         return false;
//     }
// }

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int i = 0;

        for (String word : words) {
            for (char ch : word.toCharArray()) {
                if (i < n && ch == s.charAt(i)) {
                    i++;
                } else {
                    return false;
                }
            }

            if (i == n) {
                return true;
            }
        }

        return false;
    }
}