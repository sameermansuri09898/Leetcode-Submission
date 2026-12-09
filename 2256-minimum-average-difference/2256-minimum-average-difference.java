class Solution {
    public int minimumAverageDifference(int[] nums) {
        int len = nums.length;
        int minDiff = Integer.MAX_VALUE;
        int ans = 0;

        long prefix_sum =0;
        long total =0;

        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }


        for(int i =0;i<nums.length;i++){
            prefix_sum+=nums[i];
            long left_avg = prefix_sum/(i+1);
            long rightsum = total-prefix_sum;

            long rightavg = (i == len-1)?0:rightsum/(len-i-1);

            long diff = Math.abs(left_avg-rightavg);

            if(diff<minDiff){
                minDiff = (int) diff;
                ans =i;
            }




        }
    return ans;    
    }
}