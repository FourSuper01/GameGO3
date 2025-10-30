package game1;

import java.awt.*;
import javax.swing.*;

public class Platform {
    int x, y, w, h;
    private Image image; // เพิ่มตัวแปรเก็บภาพ

    public Platform(int x, int y, int w, int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;

        // โหลดรูป platform (ใส่ชื่อไฟล์จริงตาม assets)
        ImageIcon icon = new ImageIcon(getClass().getResource("/assets/platform.png"));
        image = icon.getImage();
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, w, h);
    }

    public void render(Graphics2D g2) {
        if (image != null) {
            g2.drawImage(image, x, y, w, h, null); // วาดภาพ
        } else {
            // ถ้าโหลดภาพไม่เจอ ใช้สี fallback
            g2.setColor(new Color(200, 150, 80));
            g2.fillRoundRect(x, y, w, h, 8, 8);
        }
    }
}
