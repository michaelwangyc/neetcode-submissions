class Solution {
    public boolean canJump(int[] nums) {
        int far = 0;
        int temp = 0;
        for(int i = 0; i < nums.length; i++){
            if(i > far) return false;
            int cur = nums[i];
            temp = i + cur;
            far = Math.max(temp, far);
        }
        return true;
    }
}
