class Solution {
    public int diagonalSum(int[][] mat) {
        int count=0;
        
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[i].length;j++){       //main hero  i+j==mat.length-1;
                if(i==j || i+j==mat.length-1){
                    count+=mat[i][j];
                    
                }

                
            }
        }
        return count;
    }
}