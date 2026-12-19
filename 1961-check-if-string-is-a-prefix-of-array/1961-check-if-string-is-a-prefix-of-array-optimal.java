class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=s.length();
        if(s.equals(words[0])) return true;
        StringBuilder sb = new StringBuilder();

        for(int i=0;i<words.length;i++){
            sb.append(words[i]);
 
            if(n==sb.length()){
                return sb.toString().equals(s);
                
            }
        }
        return false;
    }
}