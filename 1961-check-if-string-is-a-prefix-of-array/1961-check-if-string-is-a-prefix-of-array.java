class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i=0;
        int n=s.length();
        for (String word:words){
            for(char ch:word.toCharArray()){
                if(i>=n || s.charAt(i)!=ch){
                    return false;
                }
                i++;
            }
                if(i==n){
                    return true;
                }
            }
            return false;
        
    }
}