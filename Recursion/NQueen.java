public class NQueen {
    public static void solveNQueens(int n){
        char[][] board=new char[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                board[i][j]='.';
            }
        }
        placeQueens(board,0,n);
    }

    static void placeQueens(char[][] board,int row,int n){
        if(row==n){
            printBoard(board,n);
            return;
        }
        for(int col=0;col<n;col++){
            if(isSafe(board,row,col,n)){
                board[row][col]='Q';
                placeQueens(board,row+1,n);
                board[row][col]='.';
            }
        }
    }

    static boolean isSafe(char[][] board,int row,int col,int n){
        for(int i=0;i<row;i++){
        if(board[i][col]=='Q'){
            return false;
        }
    }
        for(int i=row-1,j=col-1;i>=0 && j>=0;i--,j--){
        if(board[i][j]=='Q') {
        return false;
        }
    }
        for(int i=row-1,j=col+1;i>=0 && j<n;i--,j++){
        if(board[i][j]=='Q') {
        return false;
        }
    }
    return true;
    }


    static void printBoard(char[][] board,int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.println(board[i][j]+ " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void main(String[] args){
        int n=4;
        solveNQueens(n);
    }
}
        