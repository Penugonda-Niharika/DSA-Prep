class Solution {
    void rev(int arr[], int st, int end) {
        while(st <= end) {
            int t = arr[st];
            arr[st] = arr[end];
            arr[end] = t;
            st++;
            end--;
        }
    }
    public void rotate(int[] arr, int k) {
        int n = arr.length;
        k = k%n;
        rev(arr, 0, n-1);
        rev(arr, 0, k-1);
        rev(arr, k, n-1);
    }
}