class Solution {
    public void solveSudoku(char[][] board) {
        solve(board,0,0);
    }

    public boolean solve(char[][] board,int row,int col){

       if(col ==9){
        row++;
        col =0;
       }
       if(row ==9)
        return true;
       
       if(board[row][col]!='.'){
         return solve(board, row, col + 1);
       }
       for(char ch = '1'; ch <= '9'; ch++){

        if(IsSafe(board,row,col,ch)){
            board[row][col] = ch;

             if (solve(board, row, col+1)) {
                    return true;
            }
            board[row][col] ='.';
        }
        
       } 
    return false;   
    }

    public boolean IsSafe(char [][]board,int row,int col,char ch){
        for(int i =0;i<9;i++){
            if(board[row][i] == ch){
                return false;
            }
            if(board[i][col] == ch){
                return false;
            }


            int r =  3 * (row / 3) + i / 3;
            int c =  3 * (col / 3) + i % 3;

            if(board[r][c] == ch){
                return false;
            }
        }
    return true;    
    }
}