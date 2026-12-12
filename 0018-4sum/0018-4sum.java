class Solution {
    public List<List<Integer>> fourSum(int[] arr, int target) {
        Arrays.sort(arr);
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < arr.length - 3; i++) {
            if (i > 0 && arr[i] == arr[i - 1])
                continue;
            for (int j = i + 1; j < arr.length - 2; j++) {
                if (j > i + 1 && arr[j] == arr[j - 1])
                    continue;
                int l = j + 1;
                int k = arr.length - 1;

                while (l < k) {
                    long sum = (long) arr[i] + arr[j] + arr[k] + arr[l];
                    if (sum == target) {
                        List<Integer> ls = new ArrayList<>();
                        ls.add(arr[i]);
                        ls.add(arr[j]);
                        ls.add(arr[k]);
                        ls.add(arr[l]);
                        ans.add(ls);
                        l++;
                        k--;
                        while (l < k && arr[l] == arr[l - 1])
                            l++;
                        while (l < k && arr[k] == arr[k + 1])
                            k--;
                    } else if (sum < target)
                        l++;
                    else
                        k--;
                }
            }
        }
        return ans;
    }
}