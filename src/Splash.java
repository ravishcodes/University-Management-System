import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public final class Splash extends JFrame implements Runnable {

    private static final long serialVersionUID = 1L;
    private transient Thread t;

    public Splash() {
        setTitle("Bennett University - University Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel image = IconLoader.createImageLabel(
            "splash.png",
            1000,
            650,
            "Bennett University<br/><br/>University Management System"
        );
        add(image);

        t = new Thread(this);
        t.start();

        setVisible(true);

        int x = 1;
        for (int i = 2; i <= 600; i += 4, x += 1) {
            setLocation(580 - (i / 2), 350 - (i / 2));
            setSize(i + 3 * x, i + x / 2);

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    @Override
    public void run() {
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        SwingUtilities.invokeLater(() -> {
            setVisible(false);
            dispose();
            new Login();
        });
    }

    public static void main(String[] args) {
        new Splash();
    }
}
