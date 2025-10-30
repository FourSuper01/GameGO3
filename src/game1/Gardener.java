package game1;
import javax.swing.*;
import java.awt.*;

public class Gardener {
    int x, y, w, h;
    double speed = 1.4; // ความเร็วปานกลาง
    static final int WIDTH = 36;
    static final int HEIGHT = 48;

    private Image img;

    // ✅ reference ของ player
    private Player player;

    public Gardener(int x, int y, int w, int h, Player player) {
        this.x = x; 
        this.y = y; 
        this.w = w; 
        this.h = h;
        this.player = player;

        try {
            img = new ImageIcon(getClass().getResource("/assets/gardener.png")).getImage();
        } catch (Exception e) {
            System.out.println("not found gardener.png");
            img = null;
        }
    }

    //
    public void update() {
        if (player == null) return;

        int px = player.getX();
        int py = player.getY();

        // คำนวณทิศทางไปหาผู้เล่น
        double dx = px - x;
        double dy = py - y;

        double distance = Math.sqrt(dx * dx + dy * dy);

        
        if (distance > 5) {
            // normalized direction
            x += (int) Math.round((dx / distance) * speed);
            y += (int) Math.round((dy / distance) * speed);
        }
    }

    public void render(Graphics2D g2) {
        if (img != null)
            g2.drawImage(img, x, y, w, h, null);
        else {
            g2.setColor(new Color(80,160,60));
            g2.fillRect(x, y, w, h);
        }
    }

    public Rectangle getBounds() { return new Rectangle(x, y, w, h); }
}
