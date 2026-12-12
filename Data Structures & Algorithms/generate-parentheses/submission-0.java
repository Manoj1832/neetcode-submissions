class Solution {
    public List<String> generateParenthesis(int n) {
        
        List<String> ans = new ArrayList<>();

        backtrack(n,0,0,"",ans);
        return ans;
    }

    private void backtrack(int n,int open,int close,String curr,List<String> ans){
        if(open == n && close == n){
            ans.add(curr);
            return;
        }

        if(open <  n){
            backtrack(n,open+1,close,curr+"(",ans);
        }

        if(close < open){
            backtrack(n,open,close+1,curr+")",ans);
        }
    }
}
