import java.awt.Choice;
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
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public final class EnterMarks extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final Choice crollno;
    private final JComboBox<String> cbsemester;
    private final JTextField[] subjectFields = new JTextField[5];
    private final JTextField[] markFields = new JTextField[5];
    private final JButton cancel, submit;

    public EnterMarks() {
        setTitle("Enter Marks of Student");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 480);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel image = IconLoader.createImageLabel("exam.jpg", 400, 300, "Examination<br/>Marks Entry");
        image.setBounds(520, 60, 400, 300);
        add(image);

        JLabel heading = new JLabel("Enter Marks of Student");
        heading.setBounds(50, 0, 500, 60);
        heading.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(heading);

        JLabel lblrollnumber = new JLabel("Select Roll Number");
        lblrollnumber.setBounds(50, 70, 150, 20);
        add(lblrollnumber);

        crollno = new Choice();
        crollno.setBounds(200, 70, 150, 25);
        add(crollno);

        try (Conn c = new Conn();
             ResultSet rs = c.s.executeQuery("SELECT rollno FROM student ORDER BY rollno")) {
            while (rs.next()) {
                crollno.add(rs.getString("rollno"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
        }

        JLabel lblsemester = new JLabel("Select Semester");
        lblsemester.setBounds(50, 110, 150, 20);
        add(lblsemester);

        String[] semester = {
            "1st Semester", "2nd Semester", "3rd Semester", "4th Semester",
            "5th Semester", "6th Semester", "7th Semester", "8th Semester"
        };
        cbsemester = new JComboBox<>(semester);
        cbsemester.setBounds(200, 110, 150, 25);
        cbsemester.setBackground(Color.WHITE);
        add(cbsemester);

        JLabel lblentersubject = new JLabel("Enter Subject");
        lblentersubject.setBounds(100, 155, 200, 30);
        add(lblentersubject);

        JLabel lblentermarks = new JLabel("Enter Marks (/100)");
        lblentermarks.setBounds(300, 155, 200, 30);
        add(lblentermarks);

        for (int i = 0; i < 5; i++) {
            int y = 200 + (i * 30);
            subjectFields[i] = new JTextField();
            subjectFields[i].setBounds(50, y, 200, 25);
            add(subjectFields[i]);

            markFields[i] = new JTextField();
            markFields[i].setBounds(260, y, 200, 25);
            add(markFields[i]);
        }

        submit = new JButton("Submit");
        submit.setBounds(70, 375, 150, 30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        submit.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(submit);

        cancel = new JButton("Back");
        cancel.setBounds(280, 375, 150, 30);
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
            String semester = (String) cbsemester.getSelectedItem();

            if (rollno == null) {
                JOptionPane.showMessageDialog(this, "No students found. Please add a student first.");
                return;
            }

            String[] subjects = new String[5];
            int[] marks = new int[5];

            for (int i = 0; i < 5; i++) {
                subjects[i] = subjectFields[i].getText().trim();
                String markText = markFields[i].getText().trim();

                if (subjects[i].isEmpty() || markText.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Please fill in all 5 subjects and marks.");
                    return;
                }
                try {
                    marks[i] = Integer.parseInt(markText);
                    if (marks[i] < 0 || marks[i] > 100) {
                        JOptionPane.showMessageDialog(this, "Marks for Subject " + (i + 1) + " must be between 0 and 100.");
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Marks for Subject " + (i + 1) + " must be a whole number.");
                    return;
                }
            }

            String sqlSubject = "INSERT INTO subject (rollno, semester, subject1, subject2, subject3, subject4, subject5) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE subject1 = VALUES(subject1), subject2 = VALUES(subject2), "
                + "subject3 = VALUES(subject3), subject4 = VALUES(subject4), subject5 = VALUES(subject5)";

            String sqlMarks = "INSERT INTO marks (rollno, semester, marks1, marks2, marks3, marks4, marks5) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE marks1 = VALUES(marks1), marks2 = VALUES(marks2), "
                + "marks3 = VALUES(marks3), marks4 = VALUES(marks4), marks5 = VALUES(marks5)";

            try (Conn c = new Conn()) {
                c.c.setAutoCommit(false);
                try (PreparedStatement ps1 = c.prepareStatement(sqlSubject);
                     PreparedStatement ps2 = c.prepareStatement(sqlMarks)) {
                    ps1.setString(1, rollno);
                    ps1.setString(2, semester);
                    ps2.setString(1, rollno);
                    ps2.setString(2, semester);

                    for (int i = 0; i < 5; i++) {
                        ps1.setString(i + 3, subjects[i]);
                        ps2.setInt(i + 3, marks[i]);
                    }

                    ps1.executeUpdate();
                    ps2.executeUpdate();
                    c.c.commit();

                    JOptionPane.showMessageDialog(this, "Marks Inserted Successfully");
                    dispose();
                } catch (SQLException ex) {
                    c.c.rollback();
                    throw ex;
                } finally {
                    c.c.setAutoCommit(true);
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EnterMarks::new);
    }
}
