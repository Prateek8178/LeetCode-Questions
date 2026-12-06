class Solution {
    public boolean isPalindrome(int x) {
        int dummy = x;
        String n = Integer.toString(x);

        String ans = "";
        for(int i=n.length()-1; i>=0; i--){
            ans+=n.charAt(i);
        }

        if(ans.equals(Integer.toString(dummy))) return true;

        return false;
    }
}