

class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int longest = 1;

        for (int current : set) {
            // Only start counting if `current` is the start of a sequence
            if (!set.contains(current - 1)) {
                int streak = 1;

                // Step forward one number at a time using a for loop
                for (int next = current + 1; set.contains(next); next++) {
                    streak++;
                }

                if (streak > longest) {
                    longest = streak;
                }
            }
        }

        return longest;
    }
}