package game1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenuPanel extends JPanel {
    private GameMain gameMain;
    private Image background;

    public MainMenuPanel(GameMain gameMain) {
        this.gameMain = gameMain;
        setPreferredSize(new Dimension(GamePanel.W, GamePanel.H));
        setLayout(null); // ใช้ layout แบบอิสระ
        setFocusable(true);

        
        try {
            background = new ImageIcon(getClass().getResource("/assets/background.png")).getImage();
        } catch (Exception e) {
            System.out.println("not found background_menu.png");
            background = null;
        }

        // 🎮 ปุ่มเริ่มเกม
        JButton startBtn = new JButton("Start Game");
        startBtn.setBounds(330, 220, 140, 40);
        startBtn.addActionListener(e -> gameMain.showGamePanel());
        add(startBtn);

        // ❌ ปุ่มออกจากเกม
        JButton exitBtn = new JButton("Exit");
        exitBtn.setBounds(330, 280, 140, 40);
        exitBtn.addActionListener(e -> System.exit(0));
        add(exitBtn);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (background != null)
            g.drawImage(background, 0, 0, GamePanel.W, GamePanel.H, null);
        else {
            g.setColor(Color.ORANGE);
            g.fillRect(0, 0, GamePanel.W, GamePanel.H);
        }

        // 🧡 ชื่อเกม
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 32));
        g.drawString("       Golden Orange", 220, 150);
    }
}
