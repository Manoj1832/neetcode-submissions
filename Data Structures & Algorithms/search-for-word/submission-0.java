class Solution {
    public boolean exist(char[][] board, String word) {
        
        int n = board.length;
        int m = board[0].length;

        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(backtrack(board,word,i,j,0)) return true;
            }
        }
        return false;
    }

    private boolean backtrack(char board[][],String word, int r,int c,int idx){

    if(idx == word.length()) return true;

    if(r < 0 || r >= board.length || c < 0 || c >= board[0].length||
        board[r][c] != word.charAt(idx)){
            return false;
    }

    char temp = board[r][c];
    board[r][c] = '#';
    boolean found = backtrack(board,word,r+1,c,idx+1) ||
                    backtrack(board,word,r-1,c,idx+1) ||
                    backtrack(board,word,r,c+1,idx+1) ||
                    backtrack(board,word,r,c-1,idx+1);

    board[r][c] = temp;
    return found;
    }

}
