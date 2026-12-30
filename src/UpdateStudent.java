import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public final class UpdateStudent extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final JTextField tfcourse, tfaddress, tfphone, tfemail, tfbranch;
    private final JLabel labelname, labelfname, labelrollno, labeldob, labelxii;
    private final JButton submit, cancel;
    private final Choice crollno;

    public UpdateStudent() {
        setTitle("Update Student Details");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel heading = new JLabel("Update Student Details");
        heading.setBounds(50, 10, 500, 50);
        heading.setFont(new Font("Tahoma", Font.ITALIC, 35));
        add(heading);

        JLabel lblrollnumber = new JLabel("Select Roll Number");
        lblrollnumber.setBounds(50, 100, 200, 20);
        lblrollnumber.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblrollnumber);

        crollno = new Choice();
        crollno.setBounds(250, 100, 200, 25);
        add(crollno);

        JLabel lblname = new JLabel("Name");
        lblname.setBounds(50, 150, 100, 30);
        lblname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblname);

        labelname = new JLabel();
        labelname.setBounds(200, 150, 180, 30);
        labelname.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelname);

        JLabel lblfname = new JLabel("Father's Name");
        lblfname.setBounds(400, 150, 200, 30);
        lblfname.setFont(new Font("serif", Font.BOLD, 20));
        add(lblfname);

        labelfname = new JLabel();
        labelfname.setBounds(600, 150, 200, 30);
        labelfname.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelfname);

        JLabel lblrollno = new JLabel("Roll Number");
        lblrollno.setBounds(50, 200, 200, 30);
        lblrollno.setFont(new Font("serif", Font.BOLD, 20));
        add(lblrollno);

        labelrollno = new JLabel();
        labelrollno.setBounds(200, 200, 200, 30);
        labelrollno.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelrollno);

        JLabel lbldob = new JLabel("Date of Birth");
        lbldob.setBounds(400, 200, 200, 30);
        lbldob.setFont(new Font("serif", Font.BOLD, 20));
        add(lbldob);

        labeldob = new JLabel();
        labeldob.setBounds(600, 200, 200, 30);
        labeldob.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labeldob);

        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(50, 250, 200, 30);
        lbladdress.setFont(new Font("serif", Font.BOLD, 20));
        add(lbladdress);

        tfaddress = new JTextField();
        tfaddress.setBounds(200, 250, 150, 30);
        add(tfaddress);

        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(400, 250, 200, 30);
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
        tfemail.setBounds(200, 300, 150, 30);
        add(tfemail);

        JLabel lblxii = new JLabel("Class XII (%)");
        lblxii.setBounds(400, 300, 200, 30);
        lblxii.setFont(new Font("serif", Font.BOLD, 20));
        add(lblxii);

        labelxii = new JLabel();
        labelxii.setBounds(600, 300, 200, 30);
        labelxii.setFont(new Font("Tahoma", Font.PLAIN, 18));
        add(labelxii);

        JLabel lblcourse = new JLabel("Course");
        lblcourse.setBounds(50, 350, 200, 30);
        lblcourse.setFont(new Font("serif", Font.BOLD, 20));
        add(lblcourse);

        tfcourse = new JTextField();
        tfcourse.setBounds(200, 350, 150, 30);
        add(tfcourse);

        JLabel lblbranch = new JLabel("Branch");
        lblbranch.setBounds(400, 350, 200, 30);
        lblbranch.setFont(new Font("serif", Font.BOLD, 20));
        add(lblbranch);

        tfbranch = new JTextField();
        tfbranch.setBounds(600, 350, 150, 30);
        add(tfbranch);

        loadRollNumbers();
        loadSelectedStudent();

        crollno.addItemListener(ie -> loadSelectedStudent());

        submit = new JButton("Update");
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

    private void loadRollNumbers() {
        try (Conn c = new Conn();
             ResultSet rs = c.s.executeQuery("SELECT rollno FROM student ORDER BY rollno")) {
            while (rs.next()) {
                crollno.add(rs.getString("rollno"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadSelectedStudent() {
        String selected = crollno.getSelectedItem();
        if (selected == null) {
            return;
        }
        String query = "SELECT * FROM student WHERE rollno = ?";
        try (Conn c = new Conn();
             PreparedStatement ps = c.prepareStatement(query)) {
            ps.setString(1, selected);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    labelname.setText(rs.getString("name"));
                    labelfname.setText(rs.getString("fname"));
                    labeldob.setText(rs.getString("dob"));
                    tfaddress.setText(rs.getString("address"));
                    tfphone.setText(rs.getString("phone"));
                    tfemail.setText(rs.getString("email"));
                    labelxii.setText(rs.getString("class_xii"));
                    labelrollno.setText(rs.getString("rollno"));
                    tfcourse.setText(rs.getString("course"));
                    tfbranch.setText(rs.getString("branch"));
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submit) {
            String rollno = labelrollno.getText().trim();
            String address = tfaddress.getText().trim();
            String phone = tfphone.getText().trim();
            String email = tfemail.getText().trim();
            String course = tfcourse.getText().trim();
            String branch = tfbranch.getText().trim();

            if (rollno.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No student record selected.");
                return;
            }
            if (address.isEmpty() || phone.isEmpty() || email.isEmpty() || course.isEmpty() || branch.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all editable fields.");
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

            String query = "UPDATE student SET address = ?, phone = ?, email = ?, course = ?, branch = ? WHERE rollno = ?";
            try (Conn con = new Conn();
                 PreparedStatement ps = con.prepareStatement(query)) {
                ps.setString(1, address);
                ps.setString(2, phone);
                ps.setString(3, email);
                ps.setString(4, course);
                ps.setString(5, branch);
                ps.setString(6, rollno);
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Student Details Updated Successfully");
                dispose();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(UpdateStudent::new);
    }
}
