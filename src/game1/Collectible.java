package game1;
import javax.swing.*;
import java.awt.*;

public class Collectible {
    int x,y,w,h;
    boolean collected = false;
    private Image img;

    public Collectible(int x,int y,int w,int h){
        this.x=x; this.y=y; this.w=w; this.h=h;

        try {
            img = new ImageIcon(getClass().getResource("/assets/golden_orange.png")).getImage();
        } catch (Exception e) {
            System.out.println("not found golden_orange.png");
            img = null;
        }
    }

    public Rectangle getBounds(){ return new Rectangle(x,y,w,h); }
    public boolean isCollected(){ return collected; }
    public void setCollected(boolean c){ collected = c; }

    public void render(Graphics2D g2){
        if (collected) return; 
        if (img != null)
            g2.drawImage(img, x, y, w, h, null);
        else {
            g2.setColor(new Color(212,175,55));
            g2.fillOval(x, y, w, h);
        }
    }
}
