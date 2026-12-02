
import java.util.*;

class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        // Step 1: Add unique elements
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        int longest = 0;

        // Step 2: Iterate over unique elements
        for (int num : set) {

            // Check starting point
            if (!set.contains(num - 1)) {

                int current = num;
                int count = 1;

                // Find consecutive elements
                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
