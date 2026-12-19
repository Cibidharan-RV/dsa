class Solution {
    public int jump(int[] nums) {
        int 
            max = 0,
            i = 0,
            count = 0,
            curEnd = 0
        ;
        while (i < nums.length-1) {
            max = Math.max(i+nums[i], max);

            if (i == curEnd) {
                count++;
                curEnd = max;
            }
            i++;
        }
        return count;
    }
}