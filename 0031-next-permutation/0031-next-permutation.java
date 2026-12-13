
class Solution {
    public void nextPermutation(int[] arr) {
        int n = arr.length;
        int i;

        // Step 1: Find breaking point
        for(i = n-2; i >= 0; i--) {
            if(arr[i] < arr[i+1]) break;
        }

        // If no breaking point
        if(i == -1) {
            rev(arr, 0, n-1);
            return;
        }

        // Step 2: Find next greater element and swap
        for(int j = n-1; j > i; j--) {
            if(arr[j] > arr[i]) {
                int t = arr[i];
                arr[i] = arr[j];
                arr[j] = t;
                break;
            }
        }

        // Step 3: Reverse remaining portion
        rev(arr, i+1, n-1);
    }

    void rev(int[] arr, int l, int r) {
        while(l < r) {
            int t = arr[l];
            arr[l] = arr[r];
            arr[r] = t;
            l++;
            r--;
        }
    }
}
