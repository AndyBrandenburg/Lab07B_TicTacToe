import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TicTacToeFrame{
    private static Game ticTacToeGame = new Game();

    public static void TileClicked(TicTacToeTile tile) {
        ticTacToeGame.handleMove(tile);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            //Title Panel//
            JFrame ticTacToeFrame = new JFrame("Tic Tac Toe GUI");
            ticTacToeFrame.setSize(600, 600);
            ticTacToeFrame.setLocationRelativeTo(null);
            ticTacToeFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            JPanel titlePnl = new JPanel();
            JLabel titleLbl = new JLabel("Tic Tac Toe! Select Your Move!");
            titleLbl.setHorizontalTextPosition(JLabel.CENTER);
            titleLbl.setVerticalTextPosition(JLabel.BOTTOM);
            titleLbl.setFont(new Font("Serif", Font.BOLD, 40));
            titlePnl.add(titleLbl);
            ticTacToeFrame.add(titlePnl, BorderLayout.NORTH);

            //Tic Tac Toe Panel//
            JPanel ticTacToePnl = new JPanel();
            ticTacToePnl.setLayout(new GridLayout(3, 3));
            Border ticTacToePnlBorder = BorderFactory.createLineBorder(Color.BLACK, 2);
            ticTacToePnl.setBorder(ticTacToePnlBorder);
            TicTacToeTile[][] board = new TicTacToeTile[3][3];
            for (int i = 0; i < ticTacToeGame.getBoard().length; i++) {
                for (int j = 0; j < ticTacToeGame.getBoard()[i].length; j++) {
                    TicTacToeTile tile = new TicTacToeTile(i, j);
                    board[i][j] = tile;
                    tile.addActionListener(e -> TileClicked(tile));
                    ticTacToePnl.add(tile);
                }
            }
            ticTacToeGame.board = board;
            ticTacToeFrame.add(ticTacToePnl, BorderLayout.CENTER);

            //Quit Panel//
            JPanel quitPnl = new JPanel();
            JButton quitBtn = new JButton("Quit");
            quitPnl.add(quitBtn);
            quitBtn.addActionListener((ActionEvent ae) -> {
                int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?");
                if (response == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            });
            ticTacToeFrame.add(quitPnl, BorderLayout.SOUTH);

            ticTacToeFrame.setVisible(true);
        });
    }
}
