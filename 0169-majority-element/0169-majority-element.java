class Solution {
    public int majorityElement(int[] arr) {
        int cnt = 0, cand = 0;
        for(int i=0; i<arr.length; i++) {
            if(cand == arr[i]) {
                cnt++;
            } else if(cnt == 0) {
                cand = arr[i];
                cnt++;
            } else {
                cnt--;
            }
        }
        return cand;
    }
}