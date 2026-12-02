class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max_len = 0;
        int n = s.length();

        for(int i =0;i<n;i++){
            HashSet<Character> set = new HashSet<>();

            for(int j =i;j<n;j++){
                char ch = s.charAt(j);

                if(set.contains(ch)){
                    break;
                }

                set.add(ch);
                max_len = Math.max(max_len,j-i+1);
            }
        }
    return max_len;    
    }
}