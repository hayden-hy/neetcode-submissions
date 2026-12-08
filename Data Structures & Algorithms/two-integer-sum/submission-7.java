class Solution {
    public int[] twoSum(int[] nums, int target) {
        int orderedNums[][] = new int[nums.length][2];
        for(int i =0;i<nums.length;i++){
            orderedNums[i][0] = nums[i];
            orderedNums[i][1] = i;
        } 
        Arrays.sort(orderedNums,Comparator.comparingInt(a->a[0]));
        int i=0;
        int j=nums.length-1;
        while(i<j){
            int temp=orderedNums[i][0]+orderedNums[j][0];
            if(temp<target){
                i++;
            }else if(temp>target){
                j--;
            }else{
                return new int[]{Math.min(orderedNums[i][1],orderedNums[j][1]),Math.max(orderedNums[i][1],orderedNums[j][1])};
            }
        }
        return new int[]{i,j};
    }
}
