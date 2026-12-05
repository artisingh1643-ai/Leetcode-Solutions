class Solution {
    public void rev(char[] ch, int i, int j) {
        while (i < j) {
            char temp = ch[i];
            ch[i] = ch[j];
            ch[j] = temp;
            i++;
            j--;
        }
    }
    public String reversePrefix(String word, char ch) {
        int n = word.length();
        char[] arr = word.toCharArray();
        for (int i = 0; i < n; i++) {
            if(ch == arr[i]) {
                rev(arr, 0, i);
                break;
            }
        }
        return new String(arr);
    }
}