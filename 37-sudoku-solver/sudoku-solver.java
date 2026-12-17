class Solution {
    public void solveSudoku(char[][] board) {
        solve(board) ;
        
    }
    public boolean solve(char[][]board){
        int n=board.length;
        for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){

            if(board[i][j]=='.'){
                for(char c='1'; c<='9' ;c++){
                    if(isValid(board,i,j,c)){
                        //place the number
                        board[i][j]=c;
                        // Recursively solve the remaining board

                        if(solve(board)==true)
                        return true;
                        else
                        board[i][j]='.'; //Backtracking

                    }

                }
                return false;
            }
        }
        }
        return true;
    }

    public boolean isValid(char[][] board,int row,int col,char c){
        for(int i=0;i<9;i++){

            if(board[i][col]==c)
            return false;

            if(board[row][i]==c)
            return false;

            if(board[3*(row/3)+i/3] [3*(col/3)+i%3]==c)
            return false;
        }
        return true;
    }

    // Time Complexity: O(9^N)
// Space Complexity: O(N)
// N = Number of empty cells
}