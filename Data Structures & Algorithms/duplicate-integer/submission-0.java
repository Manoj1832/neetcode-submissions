class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> seen = new HashSet<>();

        for(int num: nums){
            seen.add(num);
        }

        if(nums.length != seen.size()){
            return true;
        }

        return false;
    }
}