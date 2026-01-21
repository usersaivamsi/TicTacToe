import java.util.Scanner;

public class TicTacToe{

    // 3x3 game board
    static char[][] board = new char[3][3];

    // Initialize board with empty spaces
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    // Display the board
    static void displayBoard() {
        System.out.println("\nCurrent Board:");
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("---+---+---");
        }
    }

    // Validate move (0-based internally)
    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == ' ';
    }

    // Check if current player won
    static boolean checkWinner(char player) {
        // Rows and columns
        for (int i = 0; i < 3; i++) {
            if ((board[i][0] == player && board[i][1] == player && board[i][2] == player) ||
                (board[0][i] == player && board[1][i] == player && board[2][i] == player)) {
                return true;
            }
        }

        // Diagonals
        if ((board[0][0] == player && board[1][1] == player && board[2][2] == player) ||
            (board[0][2] == player && board[1][1] == player && board[2][0] == player)) {
            return true;
        }

        return false;
    }

    // Check draw
    static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char currentPlayer;
        boolean playAgain;

        System.out.println(" Welcome to Tic Tac Toe ");
        System.out.println("Instructions:");
        System.out.println("- Player 1: X | Player 2: O");
        System.out.println("- Enter row and column values between 1 and 3");
        System.out.println("- Example: 1 2 (Row 1, Column 2)\n");

        do {
            initializeBoard();
            currentPlayer = 'X';
            boolean gameOver = false;

            while (!gameOver) {
                displayBoard();
                System.out.println("\nPlayer " + currentPlayer + ", enter row and column (1-3):");

                int row = sc.nextInt();
                int col = sc.nextInt();

                // Convert 1-based input to 0-based index
                row--;
                col--;

                if (!isValidMove(row, col)) {
                    System.out.println(" Invalid move! Please try again.");
                    continue;
                }

                board[row][col] = currentPlayer;

                if (checkWinner(currentPlayer)) {
                    displayBoard();
                    System.out.println("\n Player " + currentPlayer + " wins!");
                    gameOver = true;
                } else if (isDraw()) {
                    displayBoard();
                    System.out.println("\n It's a draw!");
                    gameOver = true;
                } else {
                    currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                }
            }

            System.out.println("\nDo you want to play again? (y/n): ");
            playAgain = sc.next().equalsIgnoreCase("y");

        } while (playAgain);

        System.out.println("\nThank you for playing Tic Tac Toe!");
        sc.close();
    }
}