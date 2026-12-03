class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
      
        long[] cum_sum = new long[n];
         cum_sum[0] = nums[0];
        long totalsum = nums[0];
        for(int i = 1; i<n; i++){
            totalsum += nums[i];
            cum_sum[i] = cum_sum[i-1] + nums[i];
        }
        for(int i = 0; i<n; i++){
            long left_sum = cum_sum[i] - nums[i];
            long right_sum = totalsum - cum_sum[i];
            if(left_sum == right_sum){
                return i;
            }
        }
        return -1;
    }
}