package game1;

import java.awt.*;
import javax.swing.*;

public class Ladder {
    int x, y, w, h;
    private Image image; // เพิ่มตัวแปรเก็บภาพ

    public Ladder(int x, int y, int w, int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        // โหลดรูป ladder
        ImageIcon icon = new ImageIcon(getClass().getResource("/assets/ladder.png"));
        image = icon.getImage();
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, w, h);
    }

    public void render(Graphics2D g2) {
        if (image != null) {
            g2.drawImage(image, x, y, w, h, null); // วาดภาพ
        } else {
            // fallback
            g2.setColor(new Color(140, 90, 40));
            g2.fillRect(x, y, w, h);
            g2.setColor(new Color(210, 180, 140));
            for (int ry = y + 6; ry < y + h - 6; ry += 20)
                g2.fillRect(x + 4, ry, w - 8, 4);
        }
    }
}
