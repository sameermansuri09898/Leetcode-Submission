class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        map.put(0,-1);

        for(int i =0;i<nums.length;i++){
            sum+=nums[i];
            int rem = sum%k;//Same remainder means the difference of prefix sums is divisible by k
            if(map.containsKey(rem)){
                int previndex = map.get(rem);

                if(i-previndex>=2){
                    return true;
                }
            }
            else{
                map.put(rem,i);
            }
        }
    return false;    
    }
}