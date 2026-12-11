class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n = nums.length;
        int ans [] = new int [n*2];
        int index = 0;

        for(int i = 0;i<n;i++){
            ans[index] = nums[i];
            index++;
        }
        
        for(int i =n-1;i>=0;i--){
            ans[index] = nums[i];
            index++;
        }
        
    return ans;    
    }
}