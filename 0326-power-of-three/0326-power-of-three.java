class Solution {
    public boolean isPowerOfThree(int n) {
        // if(n==0) return false;
        // return n%9==0 && Math.pow(3);
        for(int i=0;i<=31;i++){
            if(Math.pow(3,i)==n){
                return true;
            }
        }
        return false;
    }
}