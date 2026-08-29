import java.awt.*;
import javax.swing.*;

public class Main {
    static JButton[][] buttons = new JButton[3][3];
    static String[][] board = new String[3][3];
    static String currentPlayer = "X";
    static int movesPlayed = 0;
    static boolean gameOver = false;
    static JLabel statusLabel;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Tic-Tac-Toe");
        frame.setSize(400,480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        statusLabel = new JLabel("Player X's turn",SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial",Font.BOLD,20));

        JPanel gridPanel = new JPanel(new GridLayout(3,3));

        for(int row=0;row<3;row++){
            for(int col=0;col<3;col++){
                board[row][col]="-";
               
                JButton button = new JButton("-");
                button.setFont(new Font("Arial",Font.BOLD,40));
                buttons[row][col] = button;

                int r= row;
                int c= col; 
                button.addActionListener(e -> handleClick(r, c));

                gridPanel.add(button);
            }
        }
        
        JButton restartButton = new JButton("Restart Game");
        restartButton.addActionListener(e -> restartGame());

        frame.add(statusLabel, BorderLayout.NORTH);
        frame.add(gridPanel, BorderLayout.CENTER);
        frame.add(restartButton, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    static void handleClick(int row, int col){
        if(gameOver ||!board[row][col].equals("-") || !currentPlayer.equals("X")){
           return;
        }

        board[row][col] = "X";
        buttons[row][col].setText("X");
        buttons[row][col].setForeground(Color.BLUE );
        movesPlayed++;

        if(checkWinnerFor("X", board)){
           gameOver = true;
           statusLabel.setText("You Win!");
           JOptionPane.showMessageDialog(null,"You wins!");
           return;
        }

        if(movesPlayed ==9){
           gameOver = true;
           statusLabel.setText("It's a draw!");
           JOptionPane.showMessageDialog(null,"It's a draw!");
           return;
        }

        currentPlayer = "O";
        statusLabel.setText("AI is thinking...");
        aiMove();
    }

    static void aiMove(){
        int[] move = findBestMove();
        int row= move[0];
        int col = move[1];

        board[row][col] = "O";
        buttons[row][col].setText("O");
        buttons[row][col].setForeground(Color.RED);
        movesPlayed++;

        if(checkWinnerFor("O", board)){
            gameOver = true;
            statusLabel.setText("AI Wins!");
            JOptionPane.showMessageDialog(null,"AI wins!");
            return;
        }

        if(movesPlayed == 9){
            gameOver = true;
            statusLabel.setText("It's a draw!");
            JOptionPane.showMessageDialog(null, "It's a draw!");
            return;
        }
        currentPlayer = "X";
        statusLabel.setText("Player X's turn");
    }

    static int[] findBestMove(){
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = new int[]{-1,-1};

        for(int row=0;row<3;row++){
            for(int col=0;col<3;col++){
                if(board[row][col].equals("-")){
                    board[row][col] = "O";
                    int score = minimax(board, false);
                    board[row][col] = "-";

                    if(score>bestScore){
                        bestScore = score;
                        bestMove = new int[]{row, col};
                    }
                }
            }
        }
        return bestMove;
    }

     static int minimax(String[][] b, boolean isMaximizing){
        if(checkWinnerFor("O", b)) return 1;
        if(checkWinnerFor("X", b)) return -1;
        if(isBoardFull(b)) return 0;

        if(isMaximizing){
            int best = Integer.MIN_VALUE;
            for(int row=0;row<3;row++){
                for(int col=0;col<3;col++){
                    if(b[row][col].equals("-")){
                        b[row][col] = "O";
                        best = Math.max(best, minimax(b, false));
                        b[row][col] = "-";
                    }
                }
            }
            return best;
        }else{
            int best = Integer.MAX_VALUE;
            for(int row=0;row<3;row++){
                for(int col=0;col<3;col++){
                    if(b[row][col].equals("-")){
                        b[row][col] = "X";
                        best = Math.min(best, minimax(b, true));
                        b[row][col] = "-";
                    }
                }
            }
            return best;
        }
     }

     static boolean isBoardFull(String[][] b){
        for(int row=0;row<3;row++)
            for(int col=0;col<3;col++)
                if (b[row][col].equals("-")) return false;
      return true;
     }

     static boolean checkWinnerFor(String player, String[][] b){
        for(int row=0;row<3;row++){
            if(b[row][0].equals(player) && b[row][1].equals(player) && b[row][2].equals(player)){
                return true;
            }
        }
        for(int col=0;col<3;col++){
            if(b[0][col].equals(player) && b[1][col].equals(player) && b[2][col].equals(player)){
                return true;
            }
        }
        if(b[0][0].equals(player) && b[1][1].equals(player) && b[2][2].equals(player)){
            return true;
        }
        if(b[0][2].equals(player) && b[1][1].equals(player) && b[2][0].equals(player)){
            return true;
        }
        return false;
     }
    static void restartGame() {
        for (int row=0; row<3;row++){
            for(int col = 0;col<3; col++){
                board[row][col]="-";
                buttons[row][col].setText("-");
                buttons[row][col].setForeground(Color.BLACK);
            }
        }
        currentPlayer = "X";
        movesPlayed = 0;
        gameOver = false;
        statusLabel.setText("Player X's turn");
    }
}     