class Solution {
    public boolean isValidSudoku(char[][] board) {
        //Find row,col and boxrow and boxcol of a cell
        Set<String> seen = new HashSet<>();
        for(int row = 0; row < board.length; row++){
            for(int col=0; col < board[row].length; col++){
                char value = board[row][col];
                if(value == '.') continue;
                String rowkey = value + "-row-" + row;
                String colkey = value + "-col-" + col;
                String boxkey = value + "-boxrow-" + (row/3)+"-boxcol-"+(col/3);

                if(!seen.add(rowkey)||
                    !seen.add(colkey) ||
                    !seen.add(boxkey)
                ) return false;
            }
        }
        return true;
    }
}
