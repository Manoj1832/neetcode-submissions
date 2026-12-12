class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int tar) {
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(nums,0,new ArrayList<>(),tar,ans);
        
        return ans;
    }

    private void backtrack(int [] nums, int i,ArrayList<Integer> comb,int tar,List<List<Integer>> ans){

        if(tar < 0 || i == nums.length) return;

        if(tar == 0){
            ans.add(new ArrayList<>(comb));
            return;
        }

        comb.add(nums[i]);

        backtrack(nums,i,comb,tar-nums[i],ans);

        comb.remove(comb.size()-1);

        backtrack(nums,i+1,comb,tar,ans);
    }
}
