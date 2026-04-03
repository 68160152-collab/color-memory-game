import javax.swing.*;
import java.awt.*;

public class StyledButton extends JButton {

    public StyledButton(String text) {
        super(text);
        setFocusPainted(false);
        setFont(new Font("Arial", Font.BOLD, 16));
        setForeground(Color.WHITE);
        setBackground(new Color(70,130,180));
        setBorder(BorderFactory.createEmptyBorder(10,20,10,20));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setContentAreaFilled(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(getModel().isRollover() ? getBackground().brighter() : getBackground());
        g2.fillRoundRect(0,0,getWidth(),getHeight(),30,30);

        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {}
}