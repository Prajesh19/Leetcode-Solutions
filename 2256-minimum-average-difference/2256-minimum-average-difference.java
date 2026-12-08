class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long min =Long.MAX_VALUE;
        long left=0;
        long right=0;
        long total =0;
        int ans =0;
        for(int i : nums){
            total+=i;
        }
        for(int i=0;i<n;i++){
            left += nums[i];
            right = total-left;
            long leftavg = left / (i+1);
            long rightavg = (i == n - 1) ? 0 : right / (n - i - 1);
            long  diff = Math.abs(leftavg-rightavg);
             if(diff<min){
              min = diff;
              ans = i;
             }
        }
       return ans;
    }
}