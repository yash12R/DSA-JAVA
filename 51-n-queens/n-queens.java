class Solution {

    public void solve(int col, char[][]board,List<List<String>>ans, int[]leftRow, int[]upperdiagonal, int[]lowerdiagonal,int n){
         // Base case
         if(col==n){
            List<String>temp=new ArrayList<>();

            for(int i=0;i<n;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp);
            return;
         }
         for(int row=0;row<n;row++){
            // Check whether placing a queen is safe
            if(leftRow[row]==0 && lowerdiagonal[row+col]==0 && upperdiagonal[n-1+col-row]==0){
                 // Place the queen
                 board[row][col]='Q';
                 leftRow[row]=1;
                 lowerdiagonal[row+col]=1;
                 upperdiagonal[n-1+col-row]=1;
                 // Move to the next column
                 solve(col+1,board,ans,leftRow,upperdiagonal,lowerdiagonal,n);

                 // Backtracking
                 board[row][col]='.';
                  leftRow[row]=0;
                  lowerdiagonal[row+col]=0;
                   upperdiagonal[n-1+col-row]=0;
            }
         }
    }
    public List<List<String>> solveNQueens(int n) {
        
        List<List<String>> ans=new ArrayList<>();
        char[][] board=new char[n][n];
          // Initialize the board
          for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        int[] leftRow = new int[n];
        int[] upperdiagonal = new int[2 * n - 1];
        int[] lowerdiagonal = new int[2 * n - 1];

        solve(0, board, ans, leftRow,
              upperdiagonal, lowerdiagonal, n);

        return ans;
    }
}

//Time Complexity = 0(N*N!)
//Space Complexity=0(N square)