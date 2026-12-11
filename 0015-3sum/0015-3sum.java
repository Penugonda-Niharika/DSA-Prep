
class Solution {
    public List<List<Integer>> threeSum(int[] arr) {

        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(arr);

        for (int i = 0; i < arr.length - 2; i++) {

            if (i > 0 && arr[i] == arr[i - 1])
                continue;

            int j = i + 1;
            int k = arr.length - 1;

            while (j < k) {

                int s = arr[i] + arr[j] + arr[k];

                if (s == 0) {

                    List<Integer> a = new ArrayList<>();
                    a.add(arr[i]);
                    a.add(arr[j]);
                    a.add(arr[k]);

                    ans.add(a);

                    j++;
                    k--;

                    // Skip duplicate j values
                    while (j < k && arr[j] == arr[j - 1]) {
                        j++;
                    }

                    // Skip duplicate k values
                    while (j < k && arr[k] == arr[k + 1]) {
                        k--;
                    }

                } else if (s < 0) {
                    j++;
                } else {
                    k--;
                }
            }
        }

        return ans;
    }
}
