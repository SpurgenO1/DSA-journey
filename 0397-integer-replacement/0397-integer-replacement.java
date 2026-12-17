class Solution {
    public int integerReplacement(int n) {
        if(n==1) return 0;
        int count =0;
        long num=n;
        while(num!=1){
            if(num%2==0){
                num/=2;
            }
            else if(num%4==1 || num==3){
                num-=1;
            }
            else{
                num+=1;
            }
            count++;
        }
        return count;
    }
}