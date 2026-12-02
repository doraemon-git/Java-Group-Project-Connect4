import java.util.Scanner;
import java.util.Arrays;
public class Connect4 {
    static int ROW = 6;
    static final int COLUMN = 7;
    static char Symbol = 'X';

    public static void printBoard(char[][] board){
        for(int z = 1; z <= 7; z++){
            System.out.print( " " + z + " ");
        }
        System.out.println();
        for(int i = 0; i < ROW; i ++){
            for(int j = 0; j < COLUMN; j++){
                System.out.print(" " + board[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static boolean dropPiece(char[][] board, int DroppedColumn, char symbol){
        if(DroppedColumn < 0|| DroppedColumn >= 7){
            return false;
        }
        for(int row = ROW - 1; row >= 0; row--){
            if (board[row][DroppedColumn] == '.'){
                board[row][DroppedColumn] = symbol;
                return true;
            }
        }
        return false;
    }
    public static boolean checkWin(char[][] board, char symbol) {
        int[][] dirs = {{0,1}, {1,0}, {1,1}, {1,-1}}; // right, down, down-right, down-left
        for (int r = 0; r < ROW; r++) {
            for (int c = 0; c < COLUMN; c++) {
                for (int[] d : dirs) {
                    int count = 0;
                    for (int k = 0; k < 4; k++) {
                        int nr = r + d[0] * k;
                        int nc = c + d[1] * k;
                        if (nr >= 0 && nr < ROW && nc >= 0 && nc < COLUMN && board[nr][nc] == symbol) {
                            count++;
                        }
                    }
                    if (count == 4) return true;
                }
            }
        }
        return false;
    }
    public static boolean isFull(char[][] board) {
        for (int c = 0; c < COLUMN; c++) {
            if (board[0][c] == '.') return false;
        }
        return true;
    }
    public static void main(String[] args){
        //build a 6 x 7 board

        char[][] board = new char[ROW][COLUMN];
        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COLUMN; j++){
                board[i][j] = '.';
            }
        }
        printBoard(board);
        Scanner input = new Scanner(System.in);
        char current = 'X';
        while (true) {
            System.out.println("Player " + (current == 'X' ? 1 : 2) + ", choose a column (1-7): ");
            if (!input.hasNextInt()) {
                System.out.println("Please enter a number from 1 to 7.");
                input.next();
                continue;
            }
            int col = input.nextInt() - 1;
            if (!dropPiece(board, col, current)) {
                System.out.println("Invalid move, try again.");
                continue;
            }
            printBoard(board);
            if (checkWin(board, current)) if (checkWin(board, current)) {
                if (current == 'X') {
                    System.out.println("Player 1 wins!");
                } else {
                    System.out.println("Player 2 wins!");
                }
                break;
            }
            if (isFull(board)) { System.out.println("It's a draw."); break; }
            current = (current == 'X') ? 'O' : 'X';
        }
    }
}
