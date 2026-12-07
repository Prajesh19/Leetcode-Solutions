class Solution {
    public int minimumBuckets(String hamsters) {
       int len = hamsters.length();
       char[] ch = hamsters.toCharArray();
       int food =0;
       for(int i=0;i<len;i++){
        if(ch[i]=='H'){
          if(i-1>=0 && ch[i-1]=='B'){
            continue;
           }
           if(i+1<len && ch[i+1]=='.'){
            ch[i+1]='B';
            food++;
           }else if(i-1>=0 && ch[i-1]=='.'){
            ch[i-1] ='B';
            food++;
           }
            else{
            return -1;
        }
        }
       
       }
        return food;
    }
}