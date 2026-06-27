import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private PlayerService playerService;

    public LoginFrame() {
        // Inisialisasi PlayerService untuk menangani logika database
        playerService = new PlayerService();

        // Pengaturan dasar JFrame
        setTitle("Login - Simple Game Application");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        // Inisialisasi Komponen GUI
        add(new JLabel(" Username:"));
        txtUsername = new JTextField();
        add(txtUsername);

        add(new JLabel(" Password:"));
        txtPassword = new JPasswordField();
        add(txtPassword);

        btnLogin = new JButton("Login");
        add(new JLabel("")); // Placeholder
        add(btnLogin);

        // [TODO RESULT] Implementasi aksi tombol login untuk memproses autentikasi
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // [TODO RESULT] Mengambil username dari txtUsername dan password dari txtPassword
                String username = txtUsername.getText();
                String password = new String(txtPassword.getPassword());

                // Validasi input sederhana sebelum memanggil service
                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(LoginFrame.this, "Username and Password cannot be empty!", "Input Error", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // [TODO RESULT] Memanggil playerService.login(username, password) untuk validasi ke database
                Player player = playerService.login(username, password);

                if (player != null) {
                    // [TODO RESULT] Jika login berhasil, tampilkan pesan sukses dan buka MainMenuFrame
                    JOptionPane.showMessageDialog(LoginFrame.this, "Login successful!");
                    MainMenuFrame menuFrame = new MainMenuFrame(player);
                    menuFrame.setVisible(true);
                    
                    // Menutup jendela LoginFrame setelah berhasil masuk
                        dispose(); 
                } else {
                    // [TODO RESULT] Jika login gagal, tampilkan pesan error menggunakan JOptionPane
                    JOptionPane.showMessageDialog(LoginFrame.this, "Invalid username or password!", "Login Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}