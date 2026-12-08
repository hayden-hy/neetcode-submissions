class Solution {
    public int[] twoSum(int[] nums, int target) {
        int temp;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                temp = nums[i]+nums[j];
                if(temp==target){
                    return new int[]{i,j};
                }else if(temp>target){
                    continue;
                }
            }
        }
        return new int[]{0,0};
    }
}
