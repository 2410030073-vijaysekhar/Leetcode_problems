class Solution {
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
    public void solve(int n,char board[][],List<String> list,List<List<String>> ans,int row){
        if(row==n){
            list.clear();
            for(int i=0;i<n;i++) {
                list.add(new String(board[i]));
            }
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int j=0;j<n;j++){
            if(ispossible(n,board,row,j)){
            board[row][j] = 'Q';
            solve(n,board,list,ans,row+1);
            board[row][j] = '.';
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        List<String> list = new ArrayList<>();
        char board[][] = new char[n][n];
        for(int i=0;i<n;i++) {
            Arrays.fill(board[i], '.');
        }
        solve(n,board,list,ans,0);
        return ans;
    }
}