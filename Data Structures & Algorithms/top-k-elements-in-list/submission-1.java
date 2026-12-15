

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        int[] counts = new int[n];
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            int count = 1;
            for (int j = i + 1; j < n; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                    visited[j] = true;
                }
            }
            counts[i] = count;
        }

        // Pick top k elements by highest count
        int[] result = new int[k];
        for (int pick = 0; pick < k; pick++) {
            int bestIdx = -1;
            int bestCount = -1;
            for (int i = 0; i < n; i++) {
                if (!visited[i] && counts[i] > bestCount) {
                    bestCount = counts[i];
                    bestIdx = i;
                }
            }
            result[pick] = nums[bestIdx];
            visited[bestIdx] = true;
        }
        return result;
    }
}