class Solution {
    public int[] productExceptSelf(int[] nums) {

        // Optimized Approach: Prefix and Suffix
        int n = nums.length;
        int[] result = new int[n];

        // Calculate prefix products
        result[0] = 1;

        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        // Calculate suffix products
        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            result[i] = result[i] * suffix;
            suffix = suffix * nums[i];
        }

        return result;

        /*
        // Brute Force Approach
        int[] result = new int[nums.length];
        int index = 0;
        int mul = 1;

        for (int j = 0; j < nums.length; j++) {
            for (int i = 0; i < nums.length; i++) {
                if (j == i) {
                    continue;
                }

                mul = mul * nums[i];
                System.out.println(mul);

                if (i == nums.length - 1) {
                    result[index] = mul;
                    mul = 1;
                    index++;
                }
            }

            result[index] = mul;
        }

        return result;
        */
    }
}