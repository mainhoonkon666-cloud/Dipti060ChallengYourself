class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        int m = num1.length();
        int n = num2.length();
        int[] result = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {
            int digit1 = num1.charAt(i) - '0';

            for (int j = n - 1; j >= 0; j--) {
                int digit2 = num2.charAt(j) - '0';

                int pos = i + j + 1;
                int sum = result[pos] + digit1 * digit2;

                result[pos] = sum % 10;
                result[pos - 1] += sum / 10;
            }
        }

        StringBuilder answer = new StringBuilder();
        int index = 0;

        while (index < result.length - 1 && result[index] == 0) {
            index++;
        }

        while (index < result.length) {
            answer.append(result[index++]);
        }

        return answer.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna