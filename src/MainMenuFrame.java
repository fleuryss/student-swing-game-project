import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends JFrame {
    private Player currentPlayer;
    private JButton btnStartGame;
    private JButton btnStatistics;
    private JButton btnTopScorers;
    private JButton btnExit;

    public MainMenuFrame(Player player) {
        this.currentPlayer = player;

        // Pengaturan dasar JFrame
        setTitle("Main Menu - Welcome " + currentPlayer.getUsername());
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 1, 10, 10));

        // Inisialisasi Komponen GUI
        JLabel lblWelcome = new JLabel("Welcome, " + currentPlayer.getUsername() + "!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblWelcome);

        btnStartGame = new JButton("Start New Game");
        btnStatistics = new JButton("View My Statistics");
        btnTopScorers = new JButton("View Top 5 Scorers");
        btnExit = new JButton("Exit");

        add(btnStartGame);
        add(btnStatistics);
        add(btnTopScorers);
        add(btnExit);

        //  Navigasi ke jendela permainan (GameFrame)
        btnStartGame.addActionListener(e -> {
            GameFrame gameFrame = new GameFrame(currentPlayer);
            gameFrame.setVisible(true);
            this.dispose(); // Menutup menu utama saat masuk ke permainan
        });

        //  Navigasi ke jendela statistik pribadi (StatisticsFrame)
        btnStatistics.addActionListener(e -> {
            StatisticsFrame statisticsFrame = new StatisticsFrame(currentPlayer);
            statisticsFrame.setVisible(true);
            // Main menu tetap terbuka di latar belakang
        });

        //  Navigasi ke jendela Top 5 Scorers (TopScorersFrame)
        btnTopScorers.addActionListener(e -> {
            TopScorersFrame topFrame = new TopScorersFrame();
            topFrame.setVisible(true);
        });

        //  Keluar dari aplikasi dengan aman
        btnExit.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to exit?", "Exit Confirmation", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }
}