class Solution {
    public int firstMatchingIndex(String s) {
        int left =0;
        int right = s.length()-1;
        char[] c = s.toCharArray();
        while(left<=right){
            if(c[left]==c[right]){
                return left;
            }else{
                left++;
                right--;
            }
        }
        return -1;
    }
}