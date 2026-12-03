class Solution {

    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (countSubarrays(nums, mid) <= k) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }

    private int countSubarrays(int[] nums, int maxSum) {

        int count = 1;
        int current = 0;

        for (int num : nums) {

            if (current + num <= maxSum) {
                current += num;
            } else {
                count++;
                current = num;
            }
        }

        return count;
    }
}