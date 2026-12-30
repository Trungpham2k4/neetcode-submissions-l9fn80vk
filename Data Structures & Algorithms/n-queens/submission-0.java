class Solution {

    private int[][] occupied;
    private List<List<String>> solution;

    public void backtrack(int[][] board, int row, int n){
        if (row == n) return;
        for(int col = 0; col < n; col++){
            if(occupied[row][col] == 0){
                board[row][col] = 1;
                if(row == n - 1){
                    List<String> rowEle = new ArrayList<>();
                    for(int i = 0; i < n; i++){
                        StringBuilder sb = new StringBuilder();
                        for(int j = 0; j < n; j++){
                            if(board[i][j] == 0){
                                sb.append(".");
                            }else{
                                sb.append("Q");
                            }
                        }
                        rowEle.add(sb.toString());
                    }
                    solution.add(rowEle);
                }
                for(int j = 0; j < n; j++){
                    occupied[row][j]++;
                }
                for(int i = 0; i < n; i++){
                    occupied[i][col]++;
                }
                for(int k = 0; k <= row; k++){
                    if (col - k < 0) break;
                    occupied[row - k][col - k]++;
                }
                for(int k = 1; k < n - row; k++){
                    if ((row + k == n) || (col + k == n)) break;
                    occupied[row + k][col + k]++;
                }
                for(int k = 0; k <= row; k++){
                    if(col + k == n || row - k < 0) break;
                    occupied[row - k][col + k]++;
                }
                for(int k = 0; k < n - row; k++){
                    if(row + k == n || col - k < 0) break;
                    occupied[row + k][col - k]++;
                }
                backtrack(board, row + 1, n);
                board[row][col] = 0;
                for(int j = 0; j < n; j++){
                    occupied[row][j]--;
                }
                for(int i = 0; i < n; i++){
                    occupied[i][col]--;
                }
                for(int k = 0; k <= row; k++){
                    if (col - k < 0) break;
                    occupied[row - k][col - k]--;
                }
                for(int k = 1; k < n - row; k++){
                    if ((row + k == n) || (col + k == n)) break;
                    occupied[row + k][col + k]--;
                }
                for(int k = 0; k <= row; k++){
                    if(col + k == n || row - k < 0) break;
                    occupied[row - k][col + k]--;
                }
                for(int k = 0; k < n - row; k++){
                    if(row + k == n || col - k < 0) break;
                    occupied[row + k][col - k]--;
                }
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {
        occupied = new int[n][n];
        int[][] board = new int[n][n];
        solution = new ArrayList<>();
        backtrack(board, 0, n);
        return solution;
    }
}
