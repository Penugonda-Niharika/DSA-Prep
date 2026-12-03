class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0; i<numRows; i++) {
            List<Integer> a = new ArrayList<>();
            a.add(1);
            int r = 1;
            for(int j=0; j<i; j++) {
                r *= (i-j);
                r /= (j+1);
                a.add(r);
            }
            ans.add(a);
        }
        return ans;
    }
}