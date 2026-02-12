public class SudokuSolver {
    private static final int SIZE = 9;

    public static boolean solve(int[][] board){
        for(int row = 0; row<SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    for (int num = 1; num < 10; num++) {
                        if (isValid(board, col, row, num)) {
                            board[row][col] = num;
                            if (solve(board)) {
                                return true;
                            }
                            board[row][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }
        return true; //solved
    }

    public static boolean isValid(int[][] board, int col, int row, int num){
        //Row checker
        for(int r = 0; r < SIZE; r++){
            if(board[row][r] == num){
                return false;
            }
        }
        //Column checker
        for(int c = 0; c < SIZE; c++){
            if(board[c][col] == num){
                return false;
            }
        }

        //3x3 checker
        int boxRow = row - row%3;
        int boxCol = col - col%3;

        for(int r = 0; r < 3; r++){
            for(int c = 0; c < 3; c++){
                if(board[boxRow + r][boxCol + c] == num){
                    return false;
                }
            }
        }
        return true;
    }

    public static void printBoard(int[][] board){
        for(int[] row : board){
            for(int val : row){
                System.out.print(val + " ");

            }
            System.out.println();
        }
    }

}
