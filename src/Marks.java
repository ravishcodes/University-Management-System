import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public final class Marks extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final String rollno;
    private final JComboBox<String> cbsemester;
    private final JLabel[] subjectLabels = new JLabel[5];
    private final JLabel lblstatus;
    private final JLabel lbltotal;
    private final JButton cancel;

    public Marks(String rollno) {
        this.rollno = rollno != null ? rollno.trim() : "";

        setTitle("Examination Result");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 600);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Bennett University");
        heading.setBounds(140, 15, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        add(heading);

        JLabel subheading = new JLabel("Result of Examination 2025");
        subheading.setBounds(115, 50, 320, 22);
        subheading.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(subheading);

        JLabel lblrollno = new JLabel("Roll Number - " + this.rollno);
        lblrollno.setBounds(60, 100, 400, 25);
        lblrollno.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblrollno);

        JLabel lblsem = new JLabel("Semester:");
        lblsem.setBounds(60, 138, 100, 25);
        lblsem.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblsem);

        cbsemester = new JComboBox<>();
        cbsemester.setBounds(160, 138, 180, 26);
        cbsemester.setBackground(Color.WHITE);
        add(cbsemester);

        lblstatus = new JLabel("");
        lblstatus.setBounds(60, 180, 400, 25);
        lblstatus.setFont(new Font("Tahoma", Font.ITALIC, 15));
        lblstatus.setForeground(Color.GRAY);
        add(lblstatus);

        for (int i = 0; i < 5; i++) {
            subjectLabels[i] = new JLabel();
            subjectLabels[i].setBounds(80, 215 + (i * 35), 380, 25);
            subjectLabels[i].setFont(new Font("Tahoma", Font.PLAIN, 18));
            add(subjectLabels[i]);
        }

        lbltotal = new JLabel();
        lbltotal.setBounds(80, 405, 380, 28);
        lbltotal.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(lbltotal);

        loadSemesters();
        loadMarksForSelectedSemester();
        cbsemester.addActionListener(e -> loadMarksForSelectedSemester());

        cancel = new JButton("Close");
        cancel.setBounds(200, 490, 120, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        setVisible(true);
    }

    private void loadSemesters() {
        String query = "SELECT semester FROM marks WHERE rollno = ? ORDER BY semester";
        try (Conn c = new Conn();
             PreparedStatement ps = c.prepareStatement(query)) {
            ps.setString(1, rollno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    cbsemester.addItem(rs.getString("semester"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadMarksForSelectedSemester() {
        for (JLabel lbl : subjectLabels) {
            lbl.setText("");
        }
        lbltotal.setText("");

        String semester = (String) cbsemester.getSelectedItem();
        if (semester == null) {
            lblstatus.setText("No examination records found for Roll Number " + rollno + ".");
            return;
        }
        lblstatus.setText("");

        String query = "SELECT s.subject1, s.subject2, s.subject3, s.subject4, s.subject5, "
            + "m.marks1, m.marks2, m.marks3, m.marks4, m.marks5 "
            + "FROM subject s "
            + "JOIN marks m ON s.rollno = m.rollno AND s.semester = m.semester "
            + "WHERE s.rollno = ? AND s.semester = ?";

        try (Conn c = new Conn();
             PreparedStatement ps = c.prepareStatement(query)) {
            ps.setString(1, rollno);
            ps.setString(2, semester);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int total = 0;
                    for (int i = 0; i < 5; i++) {
                        String sub = rs.getString("subject" + (i + 1));
                        int score = rs.getInt("marks" + (i + 1));
                        total += score;
                        subjectLabels[i].setText(sub + "  ------------  " + score + " / 100");
                    }
                    double percentage = total / 5.0;
                    lbltotal.setText(String.format("Total: %d / 500   (%.1f%%)", total, percentage));
                } else {
                    lblstatus.setText("No matching subject/marks data for " + semester + ".");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Marks(""));
    }
}
