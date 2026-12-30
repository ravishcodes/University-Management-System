import com.toedter.calendar.JDateChooser;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public final class AddTeacher extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final JTextField tfname, tffname, tfaddress, tfphone, tfemail, tfxii;
    private final JLabel labelempid;
    private final JDateChooser dcdob;
    private final JComboBox<String> cbcourse, cbbranch;
    private final JButton submit, cancel;

    private final Random ran = new Random();
    private final long first4 = Math.abs(ran.nextLong() % 9000L) + 1000L;

    public AddTeacher() {
        setTitle("New Teacher Information");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel heading = new JLabel("New Teacher Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 30));
        add(heading);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50, 150, 100, 30);
        lblname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblname);

        tfname = new JTextField();
        tfname.setBounds(170, 150, 150, 30);
        add(tfname);

        JLabel lblfname = new JLabel("Father's Name");
        lblfname.setBounds(400, 150, 150, 30);
        lblfname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblfname);

        tffname = new JTextField();
        tffname.setBounds(600, 150, 150, 30);
        add(tffname);

        JLabel lblempid = new JLabel("Employee ID");
        lblempid.setBounds(50, 200, 150, 30);
        lblempid.setFont(new Font("serif", Font.BOLD, 20));
        add(lblempid);

        labelempid = new JLabel("10" + first4);
        labelempid.setBounds(200, 200, 150, 30);
        labelempid.setFont(new Font("serif", Font.BOLD, 20));
        add(labelempid);

        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(400, 200, 150, 30);
        lbldob.setFont(new Font("serif", Font.BOLD, 20));
        add(lbldob);

        dcdob = new JDateChooser();
        dcdob.setBounds(600, 200, 200, 30);
        Calendar cal = Calendar.getInstance();
        cal.set(2000, Calendar.DECEMBER, 31);
        dcdob.setMaxSelectableDate(cal.getTime());
        add(dcdob);

        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(50, 250, 150, 30);
        lbladdress.setFont(new Font("serif", Font.BOLD, 20));
        add(lbladdress);

        tfaddress = new JTextField();
        tfaddress.setBounds(170, 250, 150, 30);
        add(tfaddress);

        JLabel lblphone = new JLabel("Phone No.");
        lblphone.setBounds(400, 250, 150, 30);
        lblphone.setFont(new Font("serif", Font.BOLD, 20));
        add(lblphone);

        tfphone = new JTextField();
        tfphone.setBounds(600, 250, 150, 30);
        add(tfphone);

        JLabel lblemail = new JLabel("Email Id");
        lblemail.setBounds(50, 300, 200, 30);
        lblemail.setFont(new Font("serif", Font.BOLD, 20));
        add(lblemail);

        tfemail = new JTextField();
        tfemail.setBounds(170, 300, 150, 30);
        add(tfemail);

        JLabel lblxii = new JLabel("Class XII (%)");
        lblxii.setBounds(400, 300, 200, 30);
        lblxii.setFont(new Font("serif", Font.BOLD, 20));
        add(lblxii);

        tfxii = new JTextField();
        tfxii.setBounds(600, 300, 150, 30);
        add(tfxii);

        JLabel lblcourse = new JLabel("Qualification");
        lblcourse.setBounds(50, 350, 200, 30);
        lblcourse.setFont(new Font("serif", Font.BOLD, 20));
        add(lblcourse);

        String[] qualification = {"B.Tech", "BBA", "BCA", "BSc", "MSc", "MBA", "MCA", "MCom", "MA", "BA", "PhD"};
        cbcourse = new JComboBox<>(qualification);
        cbcourse.setBounds(170, 350, 150, 30);
        cbcourse.setBackground(Color.WHITE);
        add(cbcourse);

        JLabel lblbranch = new JLabel("Department");
        lblbranch.setBounds(400, 350, 200, 30);
        lblbranch.setFont(new Font("serif", Font.BOLD, 20));
        add(lblbranch);

        String[] department = {"Computer Science", "Electronics", "Mechanical", "Civil", "IT"};
        cbbranch = new JComboBox<>(department);
        cbbranch.setBounds(600, 350, 150, 30);
        cbbranch.setBackground(Color.WHITE);
        add(cbbranch);

        submit = new JButton("Submit");
        submit.setBounds(250, 450, 120, 30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setBounds(450, 450, 120, 30);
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
            String name = tfname.getText().trim();
            String fname = tffname.getText().trim();
            String empid = labelempid.getText().trim();
            String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText().trim();
            String address = tfaddress.getText().trim();
            String phone = tfphone.getText().trim();
            String email = tfemail.getText().trim();
            String xii = tfxii.getText().trim();
            String qualification = (String) cbcourse.getSelectedItem();
            String department = (String) cbbranch.getSelectedItem();

            if (name.isEmpty() || fname.isEmpty() || dob.isEmpty() || address.isEmpty()
                    || phone.isEmpty() || email.isEmpty() || xii.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields before submitting.");
                return;
            }
            if (!phone.matches("\\d{10}")) {
                JOptionPane.showMessageDialog(this, "Phone number must be exactly 10 digits.");
                return;
            }
            if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
                JOptionPane.showMessageDialog(this, "Please enter a valid email address.");
                return;
            }
            try {
                double pct = Double.parseDouble(xii);
                if (pct < 0 || pct > 100) {
                    JOptionPane.showMessageDialog(this, "Class XII percentage must be between 0 and 100.");
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Class XII percentage must be a valid number.");
                return;
            }

            String query = "INSERT INTO teacher (name, fname, empid, dob, address, phone, email, class_xii, course, branch) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            try (Conn con = new Conn();
                 PreparedStatement ps = con.prepareStatement(query)) {
                ps.setString(1, name);
                ps.setString(2, fname);
                ps.setString(3, empid);
                ps.setString(4, dob);
                ps.setString(5, address);
                ps.setString(6, phone);
                ps.setString(7, email);
                ps.setString(8, xii);
                ps.setString(9, qualification);
                ps.setString(10, department);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Employee Details Inserted Successfully");
                dispose();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(AddTeacher::new);
    }
}
