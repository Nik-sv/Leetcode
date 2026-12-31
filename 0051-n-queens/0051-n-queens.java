class Solution {
    public List<List<String>> solveNQueens(int n) {
        
        List<List<String>> result = new ArrayList<>();


        char[][] board = new char[n][n];

        // initialize the board

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i],'.');
        }

        solve(0,board,result,n);

        return result;
    }


    void solve(int row, char[][] board, List<List<String>> result, int n) {
           
        //    Base Case
             if (row == n) {

                List<String> solution = new ArrayList<>();

                for(int i = 0; i < n; i++) {
                    solution.add(new String(board[i]));
                }

                result.add(solution);
                return;
             }


            //  Try Every Coloumn

            for (int col = 0; col < n; col++) {
                  
                  if (isSafe(row,col,board,n)) {

                    // choose

                    board[row][col] = 'Q';

                    // Explore 

                    solve(row + 1, board, result, n);


                    // Undo
                    board[row][col] = '.';


                }
            }

         }


         boolean isSafe(int row, int col, char[][] board, int n) {

            // Check same coloumn

            for (int i = 0; i < row; i++) {

                if (board[i][col] == 'Q') {
                    return false;
                }
            }

            // Check upper-left digonal 

            int i = row-1;
            int j = col-1;

            while (i>= 0 && j >= 0) {

                if (board[i][j] == 'Q') {
                    return false;
                }

                i--;
                j--;
            }


            // Check upper-left digonal

            i = row-1;
            j = col+1;

            while (i >= 0 && j < n) {

                if (board[i][j] == 'Q') {
                    return false;
                }

                i--;
                j++;
            }


            return true;
    }



}