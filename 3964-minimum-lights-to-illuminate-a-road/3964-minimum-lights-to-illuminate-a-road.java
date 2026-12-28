class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] arr = new int[n+1];
        for(int i=0;i<n;i++){
            int v = lights[i];
            if(v>0){
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                arr[left]++;
                arr[right + 1]--;
            }
        }
        int activeBulbs = 0;
        int additionalBulbs = 0;
        int coverUntil = -1;
        for (int i = 0; i < n; i++) {
            activeBulbs += arr[i];
            if (activeBulbs == 0 && i > coverUntil) {
                additionalBulbs++;
                coverUntil = i + 2;
            }
        }  
        return additionalBulbs;
    }
}