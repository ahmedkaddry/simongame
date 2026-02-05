import javax.swing.*;
import java.awt.*;

public class SimonButton extends JButton {
    private final Color baseColor;
    private final Color flashColor;
    private final int id; // 0..3

    public SimonButton(int id, Color baseColor, Color flashColor) {
        this.id = id;
        this.baseColor = baseColor;
        this.flashColor = flashColor;
        setBackground(baseColor);
        setOpaque(true);
        setBorderPainted(false);
        setFocusPainted(false);
    }

    public int getId() {
        return id;
    }

    public void flash() {
        setBackground(flashColor);
        Timer t = new Timer(300, e -> setBackground(baseColor));
        t.setRepeats(false);
        t.start();
    }
}
