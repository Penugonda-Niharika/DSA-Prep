class Solution {
    public int findMaxConsecutiveOnes(int[] arr) {
        int cnt = 0, max = 0;
        for(int i=0; i<arr.length; i++) {
            if(arr[i] == 1) {
                cnt++;
            } else {
                max = Math.max(max, cnt);
                cnt = 0;
            }
        }
        max = Math.max(max, cnt);
        return max;
    }
}