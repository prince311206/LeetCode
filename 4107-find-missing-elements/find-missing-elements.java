class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        List<Integer> ls = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            min = Math.min(min, nums[i]);
            max = Math.max(max, nums[i]);
            ls.add(nums[i]);
        }
        List<Integer> missing = new ArrayList<>();
        for (int j = min; j <= max; j++) {
            if (!ls.contains(j)) {
                missing.add(j);
            }
        }
        return missing;
    }
}