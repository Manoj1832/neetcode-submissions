class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int tar) {
        
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        backtrack(nums,0,new ArrayList<>(),tar,ans);
        return ans;
    }

    private void backtrack(int nums[],int i,List<Integer> comb,int tar,List<List<Integer>> ans){

        if(tar==0){
            ans.add(new ArrayList<>(comb));
            return;
        }

        if (i == nums.length || nums[i] > tar) return;
        comb.add(nums[i]);

        backtrack(nums,i+1,comb,tar-nums[i],ans);
        comb.remove(comb.size()-1);

        while(i +1 < nums.length && nums[i] == nums[i+1]){
            i++;
        }

        backtrack(nums,i+1,comb,tar,ans);


    }
}
