class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] frequency = new int[2001];
        // Count frequency
        for (int i = 0; i < nums.length; i++) {
            frequency[nums[i] + 1000]++;
        }
        int[] ans = new int[k];
        int index = 0;
        // Find k most frequent elements
        for (int f = nums.length; f > 0 && index < k; f--) {
            for (int i = 0; i < frequency.length && index < k; i++) {
                if (frequency[i] == f) {
                    ans[index] = i - 1000;
                    index++;
                }
            }
        }
        return ans;
    }
}