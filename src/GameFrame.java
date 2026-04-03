import javax.swing.*;

public class GameFrame extends JFrame {

    public GameFrame() {
        setTitle("🎮 Color Memory Game");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        showMenu();
        setVisible(true);
    }

    public void showMenu(){
        setContentPane(new MenuPanel(this));
        revalidate();
    }

    public void startGame(int speed){
        setContentPane(new GamePanel(this, speed));
        revalidate();
    }

    // ✅ ต้องมีอันนี้
    public void showLeaderboard(){
        setContentPane(new LeaderboardPanel(this));
        revalidate();
    }
}