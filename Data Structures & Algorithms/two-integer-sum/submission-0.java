class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] result;
        for(int i=0; i<nums.length-1; i++){
            for (int j=0; j<nums.length; j++){
                if((nums[i]+nums[j]==target) && i!=j){
                    result = new int[]{i,j};
                    return result;
                }
            }
        }
        return new int[0];
    }
}
