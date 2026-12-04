class Solution {
    public boolean areOccurrencesEqual(String s) {
        HashMap<Character,Integer>map = new HashMap<>();

        for(int i =0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        int firstFreq = map.values().iterator().next();

        for(int freq:map.values()){
            if(freq!=firstFreq){
                return false;
            }
        }
    return true;    
    }
}