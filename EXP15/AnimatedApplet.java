
import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class AnimatedApplet extends Applet implements Runnable {

    private int x = 0;
    private int y = 50;
    private int dx = 2;
    private Thread animator;

    public void init() {
        setSize(300, 200);
        setBackground(Color.WHITE);
    }

    public void start() {
        animator = new Thread(this);
        animator.start();
    }

    public void stop() {
        if (animator != null) {
            animator.interrupt();
            animator = null;
        }
    }

    public void run() {
        while (true) {
            x += dx;

            // Reverse direction when reaching borders
            if (x > getWidth() - 50 || x < 0) {
                dx = -dx;
            }

            repaint();

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public void paint(Graphics g) {
        super.paint(g);
        g.setColor(Color.RED);
        g.fillOval(x, y, 50, 50);
    }
}