class Solution {
    public int maxProduct(int[] nums) {

        int[] curMax = new int[nums.length];
        int[] curMin = new int[nums.length];
        int max = 0; // 2
        for(int i = 0; i < nums.length; i++){

            if(i == 0){
                curMax[i] = nums[i];
                curMin[i] = nums[i];
                max = curMax[i];
                continue;
            }

            int cur = nums[i]; //2, 3, -2, 4
            int num1 = curMax[i-1] * cur;//Last CurMax * cur. 2, 6, -12, -48
            int num2 = curMin[i-1] * cur; // Last Curmin * cur. 2, 6, -6, -24
            
            curMax[i] = Math.max(cur, Math.max(num1, num2));//2, 6, -2, 4
            curMin[i] = Math.min(cur, Math.min(num1, num2));//2, 3, -12, -48

            max = Math.max(curMax[i], max);//2, 6, 6, 6

        }
        return max; // 6

        //O(n)
        //O(2n) = O(n)
    }
}