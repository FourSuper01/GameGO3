package game1;

import javax.swing.*;

public class GameMain extends JFrame {
    private GamePanel gamePanel;
    private MainMenuPanel menuPanel;

    public GameMain() {
        setTitle("Golden Orange");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        menuPanel = new MainMenuPanel(this);
        add(menuPanel);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void showGamePanel() {
        remove(menuPanel);
        gamePanel = new GamePanel();
        add(gamePanel);
        revalidate();
        repaint();
        gamePanel.startGame();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameMain()); //สร้าง GUI (หน้าต่างเกม) บน Event Dispatch Thread (EDT)
    }
}
