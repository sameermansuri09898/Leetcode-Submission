class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set = new TreeSet<>();

        for(int bulb:bulbs){
            if(set.contains(bulb)){
                set.remove(bulb);// if on than off
            }
            else{
                set.add(bulb); // onn
            }

        }
        
    return new ArrayList<>(set);  
    }
}