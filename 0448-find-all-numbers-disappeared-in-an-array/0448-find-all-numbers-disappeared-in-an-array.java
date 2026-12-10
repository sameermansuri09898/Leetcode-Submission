class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> table = new HashSet<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for(int i =0;i<nums.length;i++){
            table.add(nums[i]);
        }

        for(int i =1;i<=nums.length;i++){
            if(!table.contains(i)){
                ans.add(i);
            }
        }
    return ans;    
    }
}