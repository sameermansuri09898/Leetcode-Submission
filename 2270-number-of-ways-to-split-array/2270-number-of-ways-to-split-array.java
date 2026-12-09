class Solution {
    public int waysToSplitArray(int[] nums) {
        int total_splits = 0;
        long pref = 0;
        long total =0;

        for(int i =0;i<nums.length;i++){
            total +=nums[i];
        }

        for(int i=0;i<nums.length-1;i++){
            pref +=nums[i];
            long currnt_suffix = total-pref;

            if(pref>=currnt_suffix){
                total_splits++;
            }
            
        }
    return total_splits;    

    }
}