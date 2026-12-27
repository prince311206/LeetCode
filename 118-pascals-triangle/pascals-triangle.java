class Solution {
    public List<List<Integer>> generate(int n) {
        List<List<Integer>> ans = new ArrayList<>();
        for (int i=0;i<n;i++){
            ans.add(gernerateRow(i));
        }
        return ans;

    }
    public List<Integer> gernerateRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        long ans = 1;
        row.add(1);
        
        int r = rowIndex + 1;
        for (int i = 1; i < r; i++) {
            ans = ans * (r - i);
            ans = ans / i;
            row.add((int) ans);
        }
        
        return row;
    }
}
