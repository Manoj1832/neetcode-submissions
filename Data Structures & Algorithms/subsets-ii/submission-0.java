class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        
        Arrays.sort(nums);

        List<List<Integer>> ans = new ArrayList<>();

        backtrack(nums,0,ans,new ArrayList<>());
        return ans;
    }

    void backtrack(int nums[], int i, List<List<Integer>> ans,List<Integer> curr){

        if(i == nums.length){
            ans.add(new ArrayList<>(curr));
            return;
        }

        //inclusion
        curr.add(nums[i]);
        backtrack(nums,i+1,ans,curr);

        //backtrack
        curr.remove(curr.size()-1);

        //exclusion
        int idx = i + 1;

        while(idx < nums.length && nums[idx] == nums[idx-1]){
            idx++;
        }

        backtrack(nums,idx,ans,curr);

    }
}
