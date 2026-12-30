import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.io.File;
import java.net.URL;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

/**
 * Loads image assets portably from the classpath (/icons/<name>) or from
 * resources/icons/<name> on disk, falling back gracefully to a styled label
 * if the optional image file has not been supplied.
 */
public final class IconLoader {

    private IconLoader() {
    }

    public static ImageIcon loadScaled(String filename, int width, int height) {
        ImageIcon raw = loadRaw(filename);
        if (raw == null || raw.getIconWidth() <= 0 || raw.getIconHeight() <= 0) {
            return null;
        }
        Image scaled = raw.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private static ImageIcon loadRaw(String filename) {
        URL resourceUrl = IconLoader.class.getResource("/icons/" + filename);
        if (resourceUrl != null) {
            return new ImageIcon(resourceUrl);
        }

        File[] candidates = new File[] {
            new File("resources/icons/" + filename),
            new File("icons/" + filename)
        };
        for (File file : candidates) {
            if (file.isFile()) {
                return new ImageIcon(file.getAbsolutePath());
            }
        }
        return null;
    }

    public static JLabel createImageLabel(String filename, int width, int height, String fallbackText) {
        ImageIcon icon = loadScaled(filename, width, height);
        if (icon != null) {
            return new JLabel(icon);
        }

        JLabel placeholder = new JLabel(
            "<html><div style='text-align:center;'>" + fallbackText + "</div></html>",
            SwingConstants.CENTER
        );
        placeholder.setOpaque(true);
        placeholder.setBackground(new Color(236, 242, 250));
        placeholder.setForeground(new Color(30, 58, 95));
        placeholder.setFont(new Font("Tahoma", Font.BOLD, width >= 800 ? 28 : 16));
        placeholder.setBorder(BorderFactory.createLineBorder(new Color(195, 210, 230), 1));
        return placeholder;
    }
}
