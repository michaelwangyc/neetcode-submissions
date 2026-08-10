class Solution {
    public int lengthOfLIS(int[] nums) { 
        if(nums.length == 1) return 1; 
        int max = 1; 
        int[] res = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            res[i] = 1;

            for (int j = 0; j < i; j++) {

                if (nums[j] < nums[i]) {
                    res[i] = Math.max(res[i], res[j] + 1);
                }
            }
            max = Math.max(max, res[i]);
        }
        return max;

    }
}
