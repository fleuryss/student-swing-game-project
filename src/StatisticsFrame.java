import javax.swing.*;
import java.awt.*;

public class StatisticsFrame extends JFrame {
    private Player currentPlayer;

    public StatisticsFrame(Player player) {
        this.currentPlayer = player;

        // Pengaturan dasar JFrame
        setTitle("My Statistics - " + currentPlayer.getUsername());
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Hanya menutup jendela ini
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 1, 10, 10));

        // Menampilkan data statistik pemain ke dalam label GUI
        JLabel lblUser = new JLabel("Player: " + currentPlayer.getUsername(), SwingConstants.CENTER);
        lblUser.setFont(new Font("Arial", Font.BOLD, 14));
        
        JLabel lblWins = new JLabel("Wins: " + currentPlayer.getWins(), SwingConstants.CENTER);
        JLabel lblLosses = new JLabel("Losses: " + currentPlayer.getLosses(), SwingConstants.CENTER);
        JLabel lblDraws = new JLabel("Draws: " + currentPlayer.getDraws(), SwingConstants.CENTER);
        JLabel lblScore = new JLabel("Total Score: " + currentPlayer.getScore(), SwingConstants.CENTER);
        lblScore.setForeground(Color.BLUE);

        JButton btnClose = new JButton("Close");
        btnClose.addActionListener(e -> this.dispose());

        // Menambahkan komponen ke frame
        add(lblUser);
        add(lblWins);
        add(lblLosses);
        add(lblDraws);
        add(lblScore);
        add(btnClose);
    }
}