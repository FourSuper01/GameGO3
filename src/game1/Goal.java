
package game1;

import java.awt.*;

public class Goal {
    private int x, y, width, height;

    public Goal(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 50;
        this.height = 60;
    }

    public void draw(Graphics g) {
        g.setColor(new Color(255, 215, 0)); // สีทอง
        g.fillRect(x, y, width, height);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, width, height);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
