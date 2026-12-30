import com.toedter.calendar.JDateChooser;
import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public final class StudentLeave extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final Choice crollno, ctime;
    private final JDateChooser dcdatef, dcdatet;
    private final JButton submit, cancel;

    public StudentLeave() {
        setTitle("Apply Leave - Student");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 540);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel heading = new JLabel("Apply Leave (Student)");
        heading.setBounds(40, 40, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblrollno = new JLabel("Search by Roll Number");
        lblrollno.setBounds(60, 100, 220, 20);
        lblrollno.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lblrollno);

        crollno = new Choice();
        crollno.setBounds(60, 130, 200, 25);
        add(crollno);

        try (Conn c = new Conn();
             ResultSet rs = c.s.executeQuery("SELECT rollno FROM student ORDER BY rollno")) {
            while (rs.next()) {
                crollno.add(rs.getString("rollno"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
        }

        JLabel lbldatef = new JLabel("Date From");
        lbldatef.setBounds(60, 180, 200, 20);
        lbldatef.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lbldatef);

        dcdatef = new JDateChooser();
        dcdatef.setBounds(60, 210, 200, 30);
        add(dcdatef);

        JLabel lbldatet = new JLabel("Date To");
        lbldatet.setBounds(60, 260, 200, 20);
        lbldatet.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lbldatet);

        dcdatet = new JDateChooser();
        dcdatet.setBounds(60, 290, 200, 30);
        add(dcdatet);

        JLabel lbltime = new JLabel("Time Duration");
        lbltime.setBounds(60, 340, 200, 20);
        lbltime.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(lbltime);

        ctime = new Choice();
        ctime.setBounds(60, 370, 200, 25);
        ctime.add("Full Day");
        ctime.add("Half Day");
        add(ctime);

        submit = new JButton("Submit");
        submit.setBounds(60, 430, 100, 30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(200, 430, 100, 30);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        cancel.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(cancel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String rollno = crollno.getSelectedItem();
            Date from = dcdatef.getDate();
            Date to = dcdatet.getDate();
            String datefrom = ((JTextField) dcdatef.getDateEditor().getUiComponent()).getText().trim();
            String dateto = ((JTextField) dcdatet.getDateEditor().getUiComponent()).getText().trim();
            String duration = ctime.getSelectedItem();

            if (rollno == null) {
                JOptionPane.showMessageDialog(this, "No students found. Please add a student first.");
                return;
            }
            if (from == null || to == null || datefrom.isEmpty() || dateto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select both Date From and Date To.");
                return;
            }
            if (to.before(from)) {
                JOptionPane.showMessageDialog(this, "Date To cannot be earlier than Date From.");
                return;
            }

            String query = "INSERT INTO studentleave (rollno, datefrom, dateto, duration) VALUES (?, ?, ?, ?)";
            try (Conn c = new Conn();
                 PreparedStatement ps = c.prepareStatement(query)) {
                ps.setString(1, rollno);
                ps.setString(2, datefrom);
                ps.setString(3, dateto);
                ps.setString(4, duration);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Leave Confirmed");
                dispose();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentLeave::new);
    }
}
