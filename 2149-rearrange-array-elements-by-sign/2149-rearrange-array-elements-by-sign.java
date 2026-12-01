class Solution {
    public int[] rearrangeArray(int[] arr) {
        int n = arr.length;
        int ans[] = new int[n];
        int pos[] = new int[n/2];
        int neg[] = new int[n/2];
        int j=0, k=0;
        for(int i=0; i<n; i++) {
            if(arr[i] < 0) {
                neg[j++] = arr[i];
            } else {
                pos[k++] = arr[i];
            }
        }
        int i = 0;
        j = 0;
        while(i<n) {
            ans[i] = pos[j];
            ans[i+1] = neg[j++];
            i += 2;
        }
        return ans;
    }
}