class Solution {
    public String resultingString(String s) {
        Stack<Character> str = new Stack<>();
        StringBuilder ans = new StringBuilder();
        for(int i = 0 ; i <s.length(); i++) {
            if (str.isEmpty()) {
                str.push(s.charAt(i));
            }else if(Math.abs(str.peek()-s.charAt(i)) == 1 || Math.abs(str.peek() - s.charAt(i)) == 25){
                str.pop();
            } else {
                str.push(s.charAt(i));
            }
        }
        for(char ch : str) {
            ans.append(ch);
        }
        return ans.toString();
    }
}