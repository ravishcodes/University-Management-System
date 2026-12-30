import java.awt.Choice;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import net.proteanit.sql.DbUtils;

public final class StudentDetail extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final Choice crollno;
    private final JTable table;
    private final JButton search, print, update, add, cancel;

    public StudentDetail() {
        setTitle("View Student Details");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        JLabel heading = new JLabel("Search by Roll Number");
        heading.setBounds(20, 20, 150, 20);
        add(heading);

        crollno = new Choice();
        crollno.setBounds(180, 20, 150, 20);
        add(crollno);

        table = new JTable();
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 100, 900, 560);
        add(jsp);

        loadInitialData();

        search = new JButton("Search");
        search.setBounds(20, 70, 80, 22);
        search.addActionListener(this);
        add(search);

        print = new JButton("Print");
        print.setBounds(120, 70, 80, 22);
        print.addActionListener(this);
        add(print);

        add = new JButton("Add");
        add.setBounds(220, 70, 80, 22);
        add.addActionListener(this);
        add(add);

        update = new JButton("Update");
        update.setBounds(320, 70, 80, 22);
        update.addActionListener(this);
        add(update);

        cancel = new JButton("Cancel");
        cancel.setBounds(420, 70, 80, 22);
        cancel.addActionListener(this);
        add(cancel);

        setSize(915, 700);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadInitialData() {
        try (Conn c = new Conn();
             ResultSet rsIds = c.s.executeQuery("SELECT rollno FROM student ORDER BY rollno")) {
            while (rsIds.next()) {
                crollno.add(rsIds.getString("rollno"));
            }
            try (ResultSet rsAll = c.s.executeQuery("SELECT * FROM student")) {
                table.setModel(DbUtils.resultSetToTableModel(rsAll));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String selected = crollno.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "No student records available to search.");
                return;
            }
            String query = "SELECT * FROM student WHERE rollno = ?";
            try (Conn c = new Conn();
                 PreparedStatement ps = c.prepareStatement(query)) {
                ps.setString(1, selected);
                try (ResultSet rs = ps.executeQuery()) {
                    table.setModel(DbUtils.resultSetToTableModel(rs));
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, Conn.friendlyError(e), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (ae.getSource() == print) {
            try {
                table.print();
            } catch (PrinterException e) {
                JOptionPane.showMessageDialog(this, "Unable to print: " + e.getMessage());
            }
        } else if (ae.getSource() == add) {
            dispose();
            new AddStudent();
        } else if (ae.getSource() == update) {
            dispose();
            new UpdateStudent();
        } else if (ae.getSource() == cancel) {
            dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentDetail::new);
    }
}
