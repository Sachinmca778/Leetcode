
class Solution {
    public int beautySum(String s) {

        int ans = 0;

        // Step 1: Starting index fix karo
        for (int i = 0; i < s.length(); i++) {

            // Step 2: Frequency array banao
            int[] freq = new int[26];

            // Step 3: Substring ko expand karo
            for (int j = i; j < s.length(); j++) {

                // Current character ki frequency increase
                freq[s.charAt(j) - 'a']++;

                int max = 0;
                int min = Integer.MAX_VALUE;

                // Step 4: Frequency calculate karo
                for (int k = 0; k < 26; k++) {

                    if (freq[k] > 0) {

                        max = Math.max(max, freq[k]);

                        min = Math.min(min, freq[k]);
                    }
                }

                ans += max - min;
            }
        }

        return ans;
    }
}
