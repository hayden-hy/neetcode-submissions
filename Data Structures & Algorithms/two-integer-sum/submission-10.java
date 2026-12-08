class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new  HashMap<Integer,Integer>();
        for(int i=0;i<nums.length;i++){
            map.putIfAbsent(nums[i],i);
        }
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(target-nums[i])){
                if(i==map.get(target-nums[i])) continue;
                return new int[]{Math.min(i,map.get(target-nums[i])),Math.max(i,map.get(target-nums[i]))};
            }
        }
        return new int[]{};
    }
}
