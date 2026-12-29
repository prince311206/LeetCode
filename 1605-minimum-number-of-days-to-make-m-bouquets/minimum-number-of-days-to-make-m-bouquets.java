class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n=bloomDay.length;
        if ((long) m * k > n) {
            return -1;
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            min = Math.min(min, bloomDay[i]);
            max = Math.max(max, bloomDay[i]);
        }
        int low = min;
        int high = max;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (possibleIf(bloomDay, mid, m, k)) {
                high = mid - 1; 
            } else {
                low = mid + 1; 
            }
        }
        return low;
    }
    private boolean possibleIf(int[] bloomDay, int day, int m, int k) {
        int cnt = 0;
        int nob = 0; 
        for (int i = 0; i < bloomDay.length; i++) {
            if (bloomDay[i] <= day) {
                cnt++;
            } else {
                nob += (cnt / k);
                cnt = 0; 
            }
        }
        nob += (cnt / k);
        return nob >= m;
    }
}