class Solution {
    public int removeDuplicates(int[] arr) {
        int n = arr.length;
        int i=0;
        int k=1;
        for(int j=1; j<n; j++) {
            if(arr[j] != arr[i]) {
                i++;
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
                k++;
            }
        }
        return k;
    }
}