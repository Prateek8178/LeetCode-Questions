class Solution {
    public int getLucky(String s, int k) {
        
        String num = "";
        for(int i=0; i<s.length(); i++){
            int value = s.charAt(i)-'a'+1;
            num+=value;
        }

        
        int ans  =0;

        while(k>0){

            ans  = 0;
        for(int i=0; i<num.length(); i++){
            ans+=num.charAt(i)-'0';
        }

        num=Integer.toString(ans);
        k--;
        }
        return ans;
    }
}