class Solution {
    public int maxSubArray(int[] arr) {
        
        int n = arr.length;
        int maxsub =arr[0];
        int res= arr[0];

        for(int i=1;i<n;i++){
            maxsub=Math.max(maxsub+arr[i],arr[i]);
            res= Math.max(res,maxsub);
        }
        return res;
    }
}
