class Solution {
    public boolean isSafe(int row, int col, char[][] board, char ch){
        for(int i=0; i<9; i++){
            if(board[row][i] == ch){
                return false;
            }
            if(board[i][col] == ch){
                return false;
            }
        }
        int startRow=3*(row/3); 
        int startCol=3*(col/3);
        for(int i=startRow; i<startRow+3; i++){
            for(int j=startCol; j<startCol+3; j++){
                if(board[i][j] == ch)return false;
            }
        }
        return true;
    }

    public boolean solve(char[][] board){
        for(int row=0; row<9; row++){
            for(int col=0; col<9; col++){
                if(board[row][col]=='.'){
                    for(char ch='1'; ch<='9'; ch++){
                        if(isSafe(row, col, board, ch)){
                            board[row][col]=ch;

                            if(solve(board))
                                return true;

                            board[row][col] = '.';
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public void solveSudoku(char[][] board) {
        solve(board);
    }
}