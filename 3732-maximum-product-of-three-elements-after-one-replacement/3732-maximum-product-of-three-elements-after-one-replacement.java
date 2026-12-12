import java.util.Arrays;
class Solution {
    public long maxProduct(int[] nums) {
        // int minus=0;
        // int zero=0;
        // for(int i : nums){
        //     if(i==0){
        //         zero++;
        //     }
        //     if(i<0){
        //         minus++;
        //     }
        // }
        // if(zero>=nums.length/2){
        //     return 0;
        // }
        // for(int i=0;i<nums.length;i++){
        //     if(minus%2==0){
        //         Arrays.sort(nums);
        //             nums[i]=10^5;
        //     }else {
        //          Arrays.sort(nums);
        //             nums[i]=-10^5;
        //     }
        // }
        // int prod=1;
        // for(int i : nums){
        //     prod*=i;
        // }
        // return prod;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]<0)
            {
                nums[i]=nums[i]*-1;
            }
        }
        Arrays.sort(nums);
        return 10l*10l*10l*10l*10l*nums[nums.length-1]*nums[nums.length-2];
    }
}