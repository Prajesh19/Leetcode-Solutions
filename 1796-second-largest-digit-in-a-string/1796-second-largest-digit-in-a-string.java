class Solution {
    public int secondHighest(String s) {
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                list.add(s.charAt(i)-'0');
            }
        }
        int max1=-1;
        int max2=-1;
        for(int i=0;i<list.size();i++){
            if(list.get(i)>max1){
                max1 = list.get(i);
            }
        }
        for(int i=0;i<list.size();i++){
            if(list.get(i)>max2 && list.get(i)<max1){
                max2 = list.get(i);
            }
        }
        return max2;
    }
}