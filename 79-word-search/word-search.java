class Solution {
    public boolean exist(char[][] board, String word) {
        int m=board.length;
        int n=board[0].length;
        for(int r=0; r<m; r++){
            for(int c=0; c<n; c++){
                if(board[r][c]==word.charAt(0)){
                boolean found=backtrack(board, word, r, c, 0);
                if(found) return true;
                }
            }
        }
        return false;
    }

    public boolean backtrack(char[][] board, String word, int row, int col, int wordindex){
        if(word.length()==wordindex) return true;
        int rows=board.length;
        int cols=board[0].length;
        if(row<0 || row>=rows || col<0 || col>=cols) return false;
        if(board[row][col]=='.' || board[row][col]!=word.charAt(wordindex)) return false;
        char ch=board[row][col];
        board[row][col]='.';

        if(backtrack(board, word, row-1, col,wordindex+1 )||
        backtrack(board, word, row+1, col,wordindex+1 )||
        backtrack(board, word, row, col-1,wordindex+1 )||
        backtrack(board, word, row, col+1,wordindex+1 )) return true;
        board[row][col]=ch;
        return false;

    }
}