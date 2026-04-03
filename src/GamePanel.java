import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class GamePanel extends JPanel implements ActionListener {

    GameFrame frame;
    int speed;

    JButton[] buttons = new JButton[4];
    JButton startButton, backButton;

    JLabel levelLabel, statusLabel;

    ArrayList<Integer> sequence = new ArrayList<>();
    ArrayList<Integer> input = new ArrayList<>();
    Random rand = new Random();

    int level = 0;
    boolean playerTurn = false;

    Color[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};
    String[] icons = {"🔴","🟢","🔵","🟡"}; // 🎨 ไอคอนแทนสี

    public GamePanel(GameFrame frame, int speed) {
        this.frame = frame;
        this.speed = speed;

        setLayout(new BorderLayout());
        setBackground(new Color(20,20,20));

        // 🔝 TOP
        JPanel top = new JPanel(new GridLayout(3,1));
        top.setBackground(new Color(20,20,20));

        levelLabel = new JLabel("⭐ Level: 0", SwingConstants.CENTER);
        levelLabel.setForeground(Color.WHITE);
        levelLabel.setFont(new Font("Arial", Font.BOLD, 22));

        statusLabel = new JLabel("Press Start 🎮", SwingConstants.CENTER);
        statusLabel.setForeground(Color.LIGHT_GRAY);

        backButton = new StyledButton("⬅ Back");
        backButton.addActionListener(e -> frame.showMenu());

        top.add(levelLabel);
        top.add(statusLabel);
        top.add(backButton);

        add(top, BorderLayout.NORTH);

        // 🎨 GRID
        JPanel grid = new JPanel(new GridLayout(2,2,15,15));
        grid.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        grid.setBackground(new Color(20,20,20));

        for(int i=0;i<4;i++){
            buttons[i] = new JButton(icons[i]);
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].setBackground(colors[i]);
            buttons[i].setFocusPainted(false);
            buttons[i].setEnabled(false);
            buttons[i].setCursor(new Cursor(Cursor.HAND_CURSOR));

            int index = i;

            // ✨ hover effect
            buttons[i].addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    buttons[index].setBackground(colors[index].brighter());
                }
                public void mouseExited(MouseEvent e) {
                    buttons[index].setBackground(colors[index]);
                }
            });

            buttons[i].addActionListener(this);
            grid.add(buttons[i]);
        }

        add(grid, BorderLayout.CENTER);

        // 🔽 START
        startButton = new StyledButton("▶ Start Game");
        startButton.addActionListener(e -> startGame());
        add(startButton, BorderLayout.SOUTH);
    }

    void startGame(){
        sequence.clear();
        level = 0;
        statusLabel.setText("Watch carefully 👀");
        nextLevel();
    }

    void nextLevel(){
        input.clear();
        sequence.add(rand.nextInt(4));
        level++;

        if(speed > 100) speed -= 10;

        levelLabel.setText("⭐ Level: " + level);
        showSequence();
    }

    void showSequence(){
        new Thread(() -> {
            try{
                playerTurn = false;
                enableButtons(false);

                Thread.sleep(500);

                for(int i : sequence){
                    Sound.play("beep.wav");

                    buttons[i].setText("✨"); // เอฟเฟกต์ตอนโชว์
                    buttons[i].setBackground(Color.WHITE);

                    Thread.sleep(speed);

                    buttons[i].setText(icons[i]);
                    buttons[i].setBackground(colors[i]);

                    Thread.sleep(speed);
                }

                statusLabel.setText("Your turn 🧠");
                playerTurn = true;
                enableButtons(true);

            }catch(Exception e){}
        }).start();
    }

    void enableButtons(boolean b){
        for(JButton btn : buttons){
            btn.setEnabled(b);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(!playerTurn) return;

        for(int i=0;i<4;i++){
            if(e.getSource() == buttons[i]){
                Sound.play("click.wav");

                // ✨ เอฟเฟกต์ตอนกด
                buttons[i].setText("💥");

                input.add(i);
                check();

                // กลับ icon เดิม
                buttons[i].setText(icons[i]);
            }
        }
    }

    void check(){
        int i = input.size() - 1;

        if(!input.get(i).equals(sequence.get(i))){
            gameOver();
            return;
        }

        if(input.size() == sequence.size()){
            enableButtons(false);
            statusLabel.setText("Good! 🎉");
            nextLevel();
        }
    }

    void gameOver(){
        playerTurn = false;
        enableButtons(false);

        HighScore.saveScore(level);

        int choice = JOptionPane.showOptionDialog(
                this,
                "💀 Game Over!\nScore: " + level,
                "Result",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                new String[]{"Play Again", "🏆 Leaderboard"},
                "Play Again"
        );

        if(choice == 0){
            startGame();
        }else{
            frame.showLeaderboard();
        }
    }
}