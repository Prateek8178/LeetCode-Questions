class Solution {
    public int captureForts(int[] forts) {
        int ans = 0;
        int prev = -1;
        int n = forts.length;

        for(int i=0; i<n; i++){
            if(forts[i]!=0){
                if(prev!=-1 && forts[i] != forts[prev]){
                    ans = Math.max(ans, i-prev-1);
                }
                prev=i;
            }
        }
        return ans;
    }
}