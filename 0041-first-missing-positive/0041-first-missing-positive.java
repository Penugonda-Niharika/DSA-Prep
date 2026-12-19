class Solution {
    public int firstMissingPositive(int[] arr) {
        int n = arr.length;
        for(int i=0; i<n; i++) {
            while(arr[i] > 0 && arr[i] <= n && arr[i] != arr[arr[i]-1]) {
                int ci = arr[i]-1;
                int t = arr[i];
                arr[i] = arr[ci];
                arr[ci] = t;
            }
        }
        for(int i=0; i<n; i++) {
            if(arr[i] != i+1) return i+1;
        }
        return n+1;
    }
}