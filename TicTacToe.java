import java.util.*;

public class TicTacToe{
    static char[] board = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args){
        System.out.println("Welcome to Tic Tac Toe game!");
        printBoard();

        while (true){
            playerMove();
            printBoard();
            char result = checkWinner();
            if (result == 'O' || result == 'X' || result == 'D'){
                System.out.println("Game Over! Result: " + 
                    (result == 'D' ? "Draw" : result + " wins!"));
                break;
            }
            System.out.println("Now AI will move");
            aiMove();
            printBoard();
            result = checkWinner();
            if (result == 'O' || result == 'X' || result == 'D'){
                System.out.println("Game Over! Result: " + 
                    (result == 'D' ? "Draw" : result + " wins!"));
                break;
            }
        }
    }

    static char checkWinner(){

        int [][] winPatterns = {
        {0,1,2}, {3,4,5}, {6,7,8},
        {0,3,6}, {1,4,7}, {2,5,8},
        {0,4,8}, {2,4,6}
        };

        for(int[] pattern: winPatterns){
            if (board[pattern[0]] != ' ' &&
                board[pattern[0]] == board[pattern[1]] &&
                board[pattern[1]] == board[pattern[2]]) {
                    return board[pattern[0]];
                }
        }

        for(char c: board){
            if(c == ' ') return ' ';
        }

        return 'D';
    }

    static void printBoard(){
        for(int i=0; i<9; i++){
            System.out.print(board[i]);
            if (i % 3 != 2) System.err.print(" | ");
            else if (i != 8) System.out.println("\n--+---+--");
        }
        System.out.println();
    }

    static void playerMove(){
        int move;
        while (true) { 
            System.out.print("Enter your move (1-9): ");
            move = sc.nextInt();
            move -= 1;
            if (move >= 0 && move < 9 && board[move] == ' ') break;
            System.out.println("Invalid move. Try again.");
        }
        board[move] = 'O';
    }

    static void aiMove(){
        int bestScore = Integer.MIN_VALUE;
        int move = -1;
        for(int i=0; i<9; i++){
            if(board[i] == ' '){
                board[i] = 'X';
                int score = minimax(false);
                board[i] = ' ';
                if(score > bestScore){
                    bestScore = score;
                    move = i;
                }
            }
        }
        board[move] = 'X';
        System.out.println("AI chose position: "+(move+1));
    }

    static int minimax(boolean isMaximizing){
        char result = checkWinner();
        if (result == 'X') return 1;
        if (result == 'O') return -1;
        if (result == 'D') return 0;

        if(isMaximizing){
            int bestScore = Integer.MIN_VALUE;
            for(int i=0; i<9; i++){
                if(board[i] == ' '){
                    board[i] ='X';
                    int score = minimax(false);
                    board[i] = ' ';
                    bestScore = Math.max(score, bestScore);
                }
            }
            return bestScore;
        }else {
            int bestScore = Integer.MAX_VALUE;
            for(int i=0; i<9; i++){
                if(board[i] == ' '){
                    board[i] = 'O';
                    int score = minimax(false);
                    board[i]=' ';
                    bestScore = Math.min(score, bestScore);
                }
            }
            return bestScore;
        }
    }
}