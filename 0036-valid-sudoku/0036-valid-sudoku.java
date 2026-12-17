class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character> checker=new HashSet<>();
        //row
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]!='.' && !checker.add(board[i][j])) return false;
            }
            checker.clear();
        }
        //column
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[j][i]!='.' &&  !checker.add(board[j][i])) return false;
            }
            checker.clear();
        }
        //box
        for(int k=0;k<9;k++){
            int start=(k/3)*3;
            int end=(k%3)*3;
            for(int i=start;i<start+3;i++){
                for(int j=end;j<end+3;j++){
                    if(board[i][j]!='.' && !checker.add(board[i][j])) return false;
                }
            }
            checker.clear();
        }
        return true;
        
    }
}