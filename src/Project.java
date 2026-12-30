import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public final class Project extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    public Project() {
        setTitle("Bennett University - Management System Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1550, 860);
        setLocationRelativeTo(null);

        JLabel image = IconLoader.createImageLabel(
            "main.png",
            1500,
            700,
            "Bennett University<br/><br/>Use the menu bar above to manage students, faculty, leave, and exams."
        );
        add(image);

        JMenuBar mb = new JMenuBar();

        // New Information
        JMenu newinfo = new JMenu("New Information");
        newinfo.setForeground(Color.BLUE);
        mb.add(newinfo);
        addMenuItem(newinfo, "New Faculty Information");
        addMenuItem(newinfo, "New Student Information");

        // Details
        JMenu details = new JMenu("View Details");
        details.setForeground(Color.RED);
        mb.add(details);
        addMenuItem(details, "View Faculty Details");
        addMenuItem(details, "View Student Details");

        // Leave
        JMenu leave = new JMenu("Apply Leave");
        leave.setForeground(Color.BLUE);
        mb.add(leave);
        addMenuItem(leave, "Faculty Leave");
        addMenuItem(leave, "Student Leave");

        // Leave Details
        JMenu leavedetails = new JMenu("Leave Details");
        leavedetails.setForeground(Color.RED);
        mb.add(leavedetails);
        addMenuItem(leavedetails, "Faculty Leave Details");
        addMenuItem(leavedetails, "Student Leave Details");

        // Exams
        JMenu exam = new JMenu("Examination");
        exam.setForeground(Color.BLUE);
        mb.add(exam);
        addMenuItem(exam, "Examination Results");
        addMenuItem(exam, "Enter Marks");

        // Update Info
        JMenu updateinfo = new JMenu("Update Details");
        updateinfo.setForeground(Color.RED);
        mb.add(updateinfo);
        addMenuItem(updateinfo, "Update Faculty Details");
        addMenuItem(updateinfo, "Update Student Details");

        // Utility
        JMenu utility = new JMenu("Utility");
        utility.setForeground(Color.BLUE);
        mb.add(utility);
        addMenuItem(utility, "Notepad");
        addMenuItem(utility, "Calculator");

        // Exit
        JMenu exit = new JMenu("Exit");
        exit.setForeground(Color.RED);
        mb.add(exit);
        addMenuItem(exit, "Exit");

        setJMenuBar(mb);
        setVisible(true);
    }

    private void addMenuItem(JMenu menu, String text) {
        JMenuItem item = new JMenuItem(text);
        item.setBackground(Color.WHITE);
        item.addActionListener(this);
        menu.add(item);
    }

    private void launchUtility(String executable, String label) {
        try {
            new ProcessBuilder(executable).start();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                this,
                "Could not launch " + label + " (" + executable + "). This utility is Windows-only.",
                "Utility Unavailable",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        String msg = ae.getActionCommand();
        switch (msg) {
            case "Exit":
                dispose();
                System.exit(0);
                break;
            case "Calculator":
                launchUtility("calc.exe", "Calculator");
                break;
            case "Notepad":
                launchUtility("notepad.exe", "Notepad");
                break;
            case "New Faculty Information":
                new AddTeacher();
                break;
            case "New Student Information":
                new AddStudent();
                break;
            case "View Faculty Details":
                new TeacherDetail();
                break;
            case "View Student Details":
                new StudentDetail();
                break;
            case "Faculty Leave":
                new FacultyLeave();
                break;
            case "Student Leave":
                new StudentLeave();
                break;
            case "Student Leave Details":
                new StudentLeaveDetails();
                break;
            case "Faculty Leave Details":
                new FacultyLeaveDetails();
                break;
            case "Update Faculty Details":
                new UpdateTeacher();
                break;
            case "Update Student Details":
                new UpdateStudent();
                break;
            case "Enter Marks":
                new EnterMarks();
                break;
            case "Examination Results":
                new ExaminationDetails();
                break;
            default:
                break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Project::new);
    }
}
