class Solution {
    public int count = 0;
    public boolean ispossible(int n,char[][] board,int row,int col){
         //up
        for(int i=row-1;i>=0;i--){
            if(board[i][col]=='Q') return false;
        }
        //left-up
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q') return false;
        }
        //right-up
        for(int i=row-1,j=col+1;i>=0 && j<n;i--,j++){
            if(board[i][j]=='Q') return false;
        }
        return true;
    }
    public void countways(int n,char board[][],int row){
            //base case
            if(row==n){
                count++;
                return;
            }
            for(int j=0;j<n;j++){
            if(ispossible(n,board,row,j)){
                board[row][j] = 'Q';
                countways(n,board,row+1);
                board[row][j] = '.';
            }
            }
    }
    public int totalNQueens(int n) {
        char board[][] = new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j] = '.';
            }
        }
        countways(n,board,0);
        return count;
    }
}