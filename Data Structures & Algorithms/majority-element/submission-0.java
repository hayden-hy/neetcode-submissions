class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
        int idx=-1,max=0;
        for( int i=0;i<nums.length;i++){
            map.putIfAbsent(nums[i],0);
            map.put(nums[i],map.get(nums[i])+1);
            if(map.get(nums[i])>max){
                max=map.get(nums[i]);
                idx=nums[i];
            }
        }
        return idx;
    }
}