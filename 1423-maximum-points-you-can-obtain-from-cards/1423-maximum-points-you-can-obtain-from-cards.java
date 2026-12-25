class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int score = 0;
        for (int i = 0; i < k; i++) score += cardPoints[i];
        int best = score;
        for (int right = 1; right <= k; right++) {
            score += cardPoints[n - right] - cardPoints[k - right];
            best = Math.max(best, score);
        }
        return best;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna