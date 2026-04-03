import javax.swing.*;
import java.awt.*;
import java.util.*;

public class LeaderboardPanel extends JPanel {

    public LeaderboardPanel(GameFrame frame) {
        setLayout(new BorderLayout());
        setBackground(new Color(20,20,20));

        // 🔝 Title
        JLabel title = new JLabel("🏆 Leaderboard", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.ORANGE);
        add(title, BorderLayout.NORTH);

        // 📊 โหลดคะแนน
        ArrayList<Integer> scores = HighScore.loadScores();

        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(new Color(20,20,20));

        // 🔥 ถ้าไม่มีคะแนน
        if(scores.size() == 0){
            JLabel empty = new JLabel("No scores yet 😢");
            empty.setFont(new Font("Arial", Font.BOLD, 22));
            empty.setForeground(Color.WHITE);
            empty.setAlignmentX(Component.CENTER_ALIGNMENT);
            center.add(Box.createVerticalGlue());
            center.add(empty);
            center.add(Box.createVerticalGlue());
        } else {
            for(int i=0;i<scores.size();i++){
                JLabel label = new JLabel((i+1) + ". " + scores.get(i));
                label.setFont(new Font("Arial", Font.BOLD, 22));
                label.setForeground(Color.WHITE);
                label.setAlignmentX(Component.CENTER_ALIGNMENT);
                center.add(Box.createVerticalStrut(10));
                center.add(label);
            }
        }

        add(center, BorderLayout.CENTER);

        // 🔽 ปุ่ม Back
        JButton back = new StyledButton("⬅ Back");
        back.addActionListener(e -> frame.showMenu());

        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(20,20,20));
        bottom.add(back);

        add(bottom, BorderLayout.SOUTH);
    }
}