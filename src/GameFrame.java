import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {
    private Player currentPlayer;
    private PlayerService playerService;
    private GameLogic gameLogic;
    private JButton[] buttons;
    private JLabel lblStatus;

    public GameFrame(Player player) {
        this.currentPlayer = player;
        this.playerService = new PlayerService();
        this.gameLogic = new GameLogic();
        this.buttons = new JButton[9];

        setTitle("Tic-Tac-Toe - Player: " + currentPlayer.getUsername());
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            final int index = i;
            // [TODO RESULT] Menghubungkan setiap tombol dengan handlePlayerMove
            buttons[i].addActionListener(e -> handlePlayerMove(index));
            boardPanel.add(buttons[i]);
        }

        lblStatus = new JLabel("Your turn (X)", SwingConstants.CENTER);
        add(boardPanel, BorderLayout.CENTER);   
        add(lblStatus, BorderLayout.SOUTH);
    }

    private void handlePlayerMove(int index) {
        // [TODO RESULT] Melakukan langkah pemain 'X' melalui gameLogic
        if (gameLogic.makeMove(index, 'X')) {
            buttons[index].setText("X");
            buttons[index].setEnabled(false);

            // [TODO RESULT] Memeriksa apakah pemain menang
            if (gameLogic.checkWinner('X')) {
                finishGame("WIN");
                return;
            }

            // [TODO RESULT] Memeriksa apakah permainan seri
            if (gameLogic.isDraw()) {
                finishGame("DRAW");
                return;
            }

            // [TODO RESULT] Menjalankan giliran komputer 'O'
            lblStatus.setText("Computer's turn...");
            int compIndex = gameLogic.computerMove();
            if (compIndex != -1 && gameLogic.makeMove(compIndex, 'O')) {
                buttons[compIndex].setText("O");
                buttons[compIndex].setEnabled(false);

                // [TODO RESULT] Memeriksa apakah komputer menang
                if (gameLogic.checkWinner('O')) {
                    finishGame("LOSE");
                    return;
                }

                // Cek seri kembali setelah langkah komputer
                if (gameLogic.isDraw()) {
                    finishGame("DRAW");
                    return;
                }
            }
            lblStatus.setText("Your turn (X)");
        }
    }

    private void finishGame(String result) {
        // [TODO RESULT] Memperbarui statistik di database setelah game berakhir
        playerService.updateStatistics(currentPlayer, result);
        
        String message = (result.equals("WIN")) ? "Congratulations! You Win!" :
                         (result.equals("LOSE")) ? "You Lose! Better luck next time." : "It's a Draw!";
        
        JOptionPane.showMessageDialog(this, message + " (+10 pts for Win, +3 pts for Draw)");

        // [TODO RESULT] Kembali ke MainMenuFrame setelah pertandingan selesai
        MainMenuFrame menuFrame = new MainMenuFrame(currentPlayer);
        menuFrame.setVisible(true);
        this.dispose();
    }
}