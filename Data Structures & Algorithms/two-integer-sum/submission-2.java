class Solution {
    public int[] twoSum(int[] nums, int target) {
        //x + y = target
        // y = target - x, since we know the target # and x will be the number 
        //we go through in the array

        for(int i = 0; i < nums.length; i++){
            for (int j = i + 1; j <nums.length; j++){
                if (nums[i] + nums[j] == target){
                    return new int[]{i, j};
                }
            }
        }
        return new int[0];
    }
}
