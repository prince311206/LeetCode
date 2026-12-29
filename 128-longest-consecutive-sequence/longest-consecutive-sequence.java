class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        Set<Integer> set = new HashSet<>(nums.length);
        for (int num : nums) {
            set.add(num); 
        }

        int longest = 0;
        int m = set.size();
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int c = num;
                int current = 1;

                while (set.contains(c + 1)) {
                    c++;
                    current++;
                }

                if (current > longest) {
                    longest = current;
                }
                if (longest * 2 > m) { 
                    return longest;
                }
            }
        }

        return longest;
    }
}