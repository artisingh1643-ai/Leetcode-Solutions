class Solution {
    public String reversePrefix(String word, char ch) {
        int n = word.length();
        Stack<Character> st = new Stack<>();
        int pos = 0;
        for (int i = 0; i < n; i++) {
            if(word.charAt(i) == ch){
                pos = i;
                break;
            }
        }
        if(pos == 0) return word;
        for(int i = 0; i <= pos; i++) st.push(word.charAt(i));
        String ans = "";
        while(!st.isEmpty()) ans += st.pop();
        return ans + word.substring(pos+1);
    }
}