class Solution {
    public boolean hasDuplicate(int[] nums) {
        int l = nums.length;
        HashSet<Integer> hashset = new HashSet<Integer>(l);
        for(int i=0;i<l;i++){
            if(hashset.contains(nums[i])){
                return true;
            }
            hashset.add(nums[i]);
        }
        return false;
    }
}