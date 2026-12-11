class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] ans = new int[2];
        for(int i=0; i<nums.length; i++) {
            int rem = target - nums[i];
            int j = 0;
            if(map.containsKey(rem)) {
                j = map.get(rem);
                ans[0] = i;
                ans[1] = j;
                return ans;
            }
            map.put(nums[i],i);
        }
        return ans;
    }
}