class Solution {
    public int[] closestPrimes(int left, int right) {
        boolean[] prime  = new boolean[right+1];

        for(int i=2; i<=right; i++){
            prime[i] = true;
        }

        for(int i=2; i*i<=right; i++){
            if(prime[i]){
                for(int j=i*i; j<=right; j+=i){
                    prime[j]=false;
                }
            }
        }
        int prev = -1;
        int num1=-1;
        int num2=-1;
        int minDiff = Integer.MAX_VALUE;

        for(int i=left; i<=right; i++){
            if(prime[i]){
                if(prev!=-1){
                    int diff = i-prev;
                
                if(diff<minDiff){
                    minDiff = diff;
                    num1=prev;
                    num2=i;
                }
                if(minDiff==2){
                    return new int[]{num1, num2};
                }
            }
            prev = i;
        }
        }
        return new int[]{num1, num2};
    }
}