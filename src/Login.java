import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public final class Login extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final JButton login;
    private final JButton cancel;
    private final JTextField fieldname;
    private final JPasswordField fieldpass;

    public Login() {
        setTitle("Login - University Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel labelname = new JLabel("Username");
        labelname.setBounds(40, 20, 100, 20);
        add(labelname);

        fieldname = new JTextField();
        fieldname.setBounds(150, 20, 150, 25);
        add(fieldname);

        JLabel labelpass = new JLabel("Password");
        labelpass.setBounds(40, 70, 100, 20);
        add(labelpass);

        fieldpass = new JPasswordField();
        fieldpass.setBounds(150, 70, 150, 25);
        add(fieldpass);

        login = new JButton("Login");
        login.setBounds(40, 140, 120, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        login.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(login);

        cancel = new JButton("Cancel");
        cancel.setBounds(180, 140, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        JLabel image = IconLoader.createImageLabel("login.png", 200, 200, "Admin<br/>Login");
        image.setBounds(350, 15, 200, 200);
        add(image);

        getRootPane().setDefaultButton(login);
        setSize(600, 280);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            String username = fieldname.getText().trim();
            char[] passwordChars = fieldpass.getPassword();
            String password = new String(passwordChars);
            Arrays.fill(passwordChars, '\0');

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both username and password.");
                return;
            }

            String query = "SELECT 1 FROM login WHERE username = ? AND password = ?";
            try (Conn c = new Conn();
                 PreparedStatement ps = c.prepareStatement(query)) {
                ps.setString(1, username);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        dispose();
                        new Project();
                    } else {
                        JOptionPane.showMessageDialog(this, "Invalid username or password. Please try again.");
                        fieldpass.setText("");
                        fieldpass.requestFocusInWindow();
                    }
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(
                    this,
                    Conn.friendlyError(e),
                    "Database Connection Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        } else if (ae.getSource() == cancel) {
            dispose();
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Login::new);
    }
}
