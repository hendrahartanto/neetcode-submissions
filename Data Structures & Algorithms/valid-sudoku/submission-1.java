/*
first thought: 
use list of hashmap for column and row to check duplicate for each row and column
so 1 list of column hashmap
1 list of row hashmap
1 list of 3x3 sub boxes (this is the tricky part) the index formula is: 3 * (i / 3) + (j / 3), simulated using notepad

*/

class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Boolean>[] rowMap = new HashMap[9];
        Map<Integer, Boolean>[] columnMap = new HashMap[9];
        Map<Integer, Boolean>[] subBoxMap = new HashMap[9];

        for(int i = 0; i < 9; i++){
            rowMap[i] = new HashMap<>();
            columnMap[i] = new HashMap<>();
            subBoxMap[i] = new HashMap<>();
        }

        for(int i = 0; i < board.length; i++){
            for(int j = 0; j < board[i].length; j++){
                if(board[i][j] == '.') continue;
                
                int subBoxIndex = 3 * (i / 3) + (j / 3);
                int val = Integer.parseInt(String.valueOf(board[i][j]));
                
                if(
                    rowMap[i].getOrDefault(val, false) || 
                    columnMap[j].getOrDefault(val, false) ||
                    subBoxMap[subBoxIndex].getOrDefault(val, false)
                ) return false;

                rowMap[i].put(val, true);
                columnMap[j].put(val, true);
                subBoxMap[subBoxIndex].put(val, true);
            }
        }

        return true;
    }
}
