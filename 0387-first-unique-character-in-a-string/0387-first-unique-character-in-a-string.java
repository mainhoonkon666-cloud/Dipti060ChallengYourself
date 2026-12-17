class Solution {
    public int firstUniqChar(String s) {
        int arr[] = new int[26];
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            arr[ch - 'a'] ++;
        }
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
           if( arr[ch - 'a'] == 1){
            return i;
           }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna