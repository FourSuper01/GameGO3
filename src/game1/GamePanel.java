package game1;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class GamePanel extends JPanel implements Runnable {
    public static final int W = 800;
    public static final int H = 480;

    private Player player;
    private java.util.List<Platform> platforms;
    private java.util.List<Ladder> ladders;
    private Gardener gardener;
    private Collectible goldenOrange;
    private Rectangle exitDoor;
 
    private Thread gameThread;
    private boolean running = false;
    private boolean gameOver = false;
    private boolean gameWin = false;

    private boolean left, right, up, down;

    // 🖼️ ภาพพื้นหลัง + ประตูเส้นชัย
    private Image backgroundImage;
    private Image goalImage;

    public GamePanel() {
        setPreferredSize(new Dimension(W, H));
        setFocusable(true);
        requestFocusInWindow(); // ready input

       
        try {
            backgroundImage = new ImageIcon(getClass().getResource("/assets/background.png")).getImage();
        } catch (Exception e) {
            System.out.println("not found background.png");
            backgroundImage = null;
        }

       
        try {
            goalImage = new ImageIcon(getClass().getResource("/assets/goal.png")).getImage();
        } catch (Exception e) {
            System.out.println("not found goal.png");
            goalImage = null;
        }

        initLevel();
        setupKeyBindings();
    }

    private void initLevel() { //use when start & end gaame
        player = new Player(50, H - 80, 36, 36); //create player bottom-left
        platforms = new ArrayList<>();
        ladders = new ArrayList<>();

        // platform base
        platforms.add(new Platform(0, H - 40, W, 40));

        // platform float
        platforms.add(new Platform(20, H - 150, 240, 20));
        platforms.add(new Platform(300, H - 220, 340, 20));
        platforms.add(new Platform(60, H - 300, 200, 20));
        platforms.add(new Platform(660, H - 180, 120, 20));

        // ladder
        ladders.add(new Ladder(110, H - 150, 28, 110));
        ladders.add(new Ladder(380, H - 220, 28, 80));
        ladders.add(new Ladder(700, H - 180, 28, 140));

        // gardener
        gardener = new Gardener(320, H - 220 - Gardener.HEIGHT, 40, 48, player); //create gardener center

        // golden orange
        goldenOrange = new Collectible(100, H - 300 - 28, 28, 28);

        // ประตูออก (จะใช้ภาพ goal.png แทนสี่เหลี่ยม)
        exitDoor = new Rectangle(W - 60, H - 40 - 64, 48, 64);
    }

    private void setupKeyBindings() {
        InputMap im = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        im.put(KeyStroke.getKeyStroke("pressed LEFT"), "leftP");
        im.put(KeyStroke.getKeyStroke("released LEFT"), "leftR");
        im.put(KeyStroke.getKeyStroke("pressed RIGHT"), "rightP");
        im.put(KeyStroke.getKeyStroke("released RIGHT"), "rightR");
        im.put(KeyStroke.getKeyStroke("pressed UP"), "upP");
        im.put(KeyStroke.getKeyStroke("released UP"), "upR");
        im.put(KeyStroke.getKeyStroke("pressed DOWN"), "downP");
        im.put(KeyStroke.getKeyStroke("released DOWN"), "downR");

        am.put("leftP", new AbstractAction() { public void actionPerformed(ActionEvent e){ left = true; }});
        am.put("leftR", new AbstractAction() { public void actionPerformed(ActionEvent e){ left = false; }});
        am.put("rightP", new AbstractAction() { public void actionPerformed(ActionEvent e){ right = true; }});
        am.put("rightR", new AbstractAction() { public void actionPerformed(ActionEvent e){ right = false; }});
        am.put("upP", new AbstractAction() { public void actionPerformed(ActionEvent e){ up = true; }});
        am.put("upR", new AbstractAction() { public void actionPerformed(ActionEvent e){ up = false; }});
        am.put("downP", new AbstractAction() { public void actionPerformed(ActionEvent e){ down = true; }});
        am.put("downR", new AbstractAction() { public void actionPerformed(ActionEvent e){ down = false; }});

        im.put(KeyStroke.getKeyStroke("pressed R"), "restart");
        am.put("restart", new AbstractAction() {
            public void actionPerformed(ActionEvent e) {
                if (gameOver || gameWin) {
                    gameOver = false;
                    gameWin = false;
                    initLevel();
                }
            }
        });
    }

    public void startGame() { //start loop game
        if (gameThread == null) {
            running = true;
            gameThread = new Thread(this);
            gameThread.start();
        }
    }

    @Override
    public void run() {
        final int FPS = 60;
        final double TPF = 1000000000.0 / FPS;
        long last = System.nanoTime();
        double acc = 0;

        while (running) {
            long now = System.nanoTime();
            acc += (now - last);
            last = now;

            while (acc >= TPF) {
                updateGame();
                acc -= TPF;
            }

            repaint();
            try { Thread.sleep(2); } catch (InterruptedException e) {}
        }
    }

    private void updateGame() {
        if (gameOver || gameWin) return;

        if (left && !right) player.moveLeft();
        else if (right && !left) player.moveRight();
        else player.stopHorizontal();

        boolean onLadder = false;
        for (Ladder l : ladders)
            if (l.getBounds().intersects(player.getBounds())) onLadder = true;

        if (onLadder) {
            player.setOnLadder(true);
            if (up) player.climbUp();
            else if (down) player.climbDown();
            else player.stopVerticalOnLadder();
        } else {
            player.setOnLadder(false);
            if (up && player.isOnGround()) player.jump();
        }

        player.applyPhysics();
        

        boolean grounded = false;
        for (Platform p : platforms) {
            Rectangle r = p.getBounds();
            if (player.getVy() >= 0) {
                Rectangle feet = new Rectangle(player.getX(), player.getY() + player.getHeight(), player.getWidth(), 2);
                if (feet.intersects(r)) {
                    player.setY(r.y - player.getHeight());
                    player.setVy(0);
                    grounded = true;
                }
            }
        }
        player.setOnGround(grounded);

        gardener.update();
        if (gardener.getBounds().intersects(player.getBounds())) gameOver = true;

        if (!goldenOrange.isCollected() && goldenOrange.getBounds().intersects(player.getBounds())) {
            goldenOrange.setCollected(true);
            player.setHasGolden(true);
        }

        // ✅ ตรวจจับถึงประตูออก
        if (player.getBounds().intersects(exitDoor)) {
            if (player.hasGolden()) gameWin = true;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 🏞️ วาดพื้นหลัง
        if (backgroundImage != null)
            g2.drawImage(backgroundImage, 0, 0, W, H, this);
        else {
            g2.setColor(new Color(135, 206, 235));
            g2.fillRect(0, 0, W, H);
        }

        // วาดส่วนประกอบของเกม
        for (Platform p : platforms) p.render(g2);
        for (Ladder l : ladders) l.render(g2);
        gardener.render(g2);
        if (!goldenOrange.isCollected()) goldenOrange.render(g2);

        // ✅ วาดประตูเส้นชัย (ใช้ภาพ goal.png)
        if (goalImage != null) {
            g2.drawImage(goalImage, exitDoor.x, exitDoor.y, exitDoor.width, exitDoor.height, this);
        } else {
            g2.setColor(Color.YELLOW);
            g2.fill(exitDoor);
            g2.setColor(Color.BLACK);
            g2.drawString("EXIT", exitDoor.x + 8, exitDoor.y + 40);
        }

        // ผู้เล่น
        player.render(g2);

        // UI
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        g2.drawString("You has Golden Orange: " + (player.hasGolden() ? "✅" : "❌"), 12, 20);

        if (gameOver)
            drawCenter(g2, "Game Over - Mission failed!", W, H , 5);
        if (gameWin)
            drawCenter(g2, "You Win - Mission accomplished! Golden orange secured!!", W, H , 10);

        g2.dispose();
    }

    private void drawCenter(Graphics2D g2, String text, int w, int h,int p) {
        g2.setFont(new Font("SansSerif", Font.BOLD, 22));
        FontMetrics fm = g2.getFontMetrics();
        int x = (w - fm.stringWidth(text)) / 2;
        int y = h / 2;
        if(p == 10){
            g2.setColor(Color.GREEN);
        }else{
            g2.setColor(Color.RED);
        }
        
        g2.drawString(text, x, y);
    }
}
