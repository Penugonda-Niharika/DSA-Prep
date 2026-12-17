class Solution {
    public List<Integer> majorityElement(int[] arr) {
        List<Integer> ans = new ArrayList<>();
        int n = arr.length;
        int cand1 = -1, cand2 = -1;
        int cnt1 = 0, cnt2 = 0;
        for(int i=0; i<n; i++) {
            if(cand1 == arr[i]) {
                cnt1++;
            } else if(cand2 == arr[i]) {
                cnt2++;
            } else if(cnt1 == 0 && cand2 != arr[i]) {
                cnt1 = 1;
                cand1 = arr[i];
            } else if(cnt2 == 0 && cand1 != arr[i]) {
                cnt2 = 1;
                cand2 = arr[i];
            } else {
                cnt1--;
                cnt2--;
            }
        }
        cnt1 = 0; 
        cnt2 = 0;
        int freq = n/3;
        for(int i=0; i<n; i++) {
            if(arr[i] == cand1) cnt1++;
            if(arr[i] == cand2) cnt2++;
        }
        if(cnt1 > freq) ans.add(cand1);
        if(cnt2 > freq && cand2 != cand1) ans.add(cand2);
        return ans;
    }
}