package game1;
import javax.swing.*;
import java.awt.*;

public class Player {
    private int x, y, width, height;
    private double vx = 0, vy = 0;
    private final double speed = 2.6;
    private final double jumpSpeed = -9.6;
    private final double gravity = 0.5;
    private boolean onGround = false;
    private boolean onLadder = false;
    private boolean hasGolden = false;

    private Image img; // ✅ เพิ่มตัวแปรรูปภาพ

    public Player(int x, int y, int w, int h) {
        this.x = x; this.y = y; this.width = w; this.height = h;

        try {
            img = new ImageIcon(getClass().getResource("/assets/player.png")).getImage();
        } catch (Exception e) {
            System.out.println("ไม่พบไฟล์ player.png");
            img = null;
        }
    }

    public void moveLeft() { vx = -speed; }
    public void moveRight() { vx = speed; }
    public void stopHorizontal() { vx = 0; }
    public void jump() { if (onGround) vy = jumpSpeed; onGround = false; }
    public void climbUp() { vy = -2.4; }
    public void climbDown() { vy = 2.4; }
    public void stopVerticalOnLadder() { vy = 0; }

    public void applyPhysics() {
        if (!onLadder) vy += gravity;
        x += (int)Math.round(vx);
        y += (int)Math.round(vy);
    }

    public void render(Graphics2D g2) {
        if (img != null)
            g2.drawImage(img, x, y, width, height, null);
        else { // ถ้ารูปหาย วาดวงกลมแทน
            g2.setColor(new Color(255, 165, 0));
            g2.fillOval(x, y, width, height);
        }
    }

    public Rectangle getBounds() { return new Rectangle(x, y, width, height); }

    // Getters & Setters
    public int getX(){return x;} public int getY(){return y;}
    public int getWidth(){return width;} public int getHeight(){return height;}
    public double getVy(){return vy;} public void setVy(double v){ vy = v; }
    public void setY(int y){ this.y = y; } public void setX(int x){ this.x = x; }
    public void setOnGround(boolean g){ onGround = g; } public boolean isOnGround(){ return onGround; }
    public void setOnLadder(boolean l){ onLadder = l; } public boolean hasGolden(){ return hasGolden; }
    public void setHasGolden(boolean g){ hasGolden = g; }
}
