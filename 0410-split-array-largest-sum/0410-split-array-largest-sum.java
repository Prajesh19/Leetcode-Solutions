class Solution {
    public int splitArray(int[] nums, int k) {
        if(k> nums.length || k<1) return -1;
        int low =0;
        int high =0;
        for(int i : nums){
            low = Math.max(low,i);
            high+=i;
        }
        int ans = -1;

        while(low<=high){
            int mid = ( high +low ) / 2;
            int count = 1;
            int currentsum =0;
            for(int i : nums){
                if(currentsum + i > mid){
                    count++;
                    currentsum = i;
                }else{
                    currentsum+=i;
                }
            }
                if(count<= k){
                    ans = mid;
                    high = mid -1;
                }else{
                    low = mid +1;
                }
        }
        return ans;
    }
}