class Solution {
    public List<Integer> getRow(int rowIndex) {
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