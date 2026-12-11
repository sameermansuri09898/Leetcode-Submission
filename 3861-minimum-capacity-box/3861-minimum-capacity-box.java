class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        int cap = Integer.MAX_VALUE;
        int index =-1;

        for(int i =0;i<capacity.length;i++){
            if(capacity[i] >= itemSize && capacity[i]<cap ){
                cap = capacity[i];
                index =i;

            }
        }
     return index;   
    }
}