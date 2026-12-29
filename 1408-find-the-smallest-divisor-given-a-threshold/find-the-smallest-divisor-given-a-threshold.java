class Solution {
    public int smallestDivisor(int[] nums, int limit) {
         int n = nums.length;
        if (n > limit) {
            return -1;
        }
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, nums[i]);
        }
        int low = 1;
        int high = max;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (sumByD(nums, mid) <= limit) {
                high = mid - 1; 
            } else {
                low = mid + 1; 
            }
        }

        return low;
    }

    private int sumByD(int[] nums, int div) {
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += (int) Math.ceil((double) nums[i] / (double) div);
        }
        return sum;
    }
}