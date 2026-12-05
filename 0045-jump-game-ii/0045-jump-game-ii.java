class Solution {
    public int jump(int[] nums) {
        int max =0;
        int temp = 0;
        int count =0;
        for(int i=0;i<nums.length-1;i++){
            max = Math.max(max,nums[i]+i);
            if(temp==i){
                count++;
                temp = max;
            }
            if(temp >= nums.length-1){
                break;
            }
        }
         return count;
    }
}