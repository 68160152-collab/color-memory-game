import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {

    public MenuPanel(GameFrame frame) {
        setLayout(new GridLayout(4,1,15,15));
        setBackground(new Color(30,30,30));

        JLabel title = new JLabel("🎮 Color Memory", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JButton easy = new StyledButton("🟢 Easy");
        JButton hard = new StyledButton("🔴 Hard");
        JButton leaderboard = new StyledButton("🏆 Leaderboard");

        easy.addActionListener(e -> frame.startGame(600));
        hard.addActionListener(e -> frame.startGame(300));

        // 🔥 สำคัญ
        leaderboard.addActionListener(e -> {
            System.out.println("CLICKED");
            frame.showLeaderboard();
        });

        add(title);
        add(easy);
        add(hard);
        add(leaderboard);
    }
}