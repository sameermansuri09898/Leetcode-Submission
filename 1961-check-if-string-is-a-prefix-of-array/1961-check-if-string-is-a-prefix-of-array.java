class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        int indexch =0;


        for(int i =0;i<n;i++){
            String str = words[i];

            for(int j=0;j<str.length();j++){
                if(indexch>=s.length()||s.charAt(indexch)!=str.charAt(j)){
                    return false;
                }
                
                indexch++;
            
            }
             if (indexch == s.length()) {
                return true;
            }
        }
    return false;    
    }
}