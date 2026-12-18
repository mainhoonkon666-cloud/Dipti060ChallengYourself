class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] charCount = new int[26];

        for(char c : magazine.toCharArray()){
            charCount[c - 'a']++;
        }

        for(char c : ransomNote.toCharArray()){
            if(charCount[c - 'a'] == 0){
                return false;
            }
            charCount[c - 'a']--;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna