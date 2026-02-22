

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

public class SimpleApplet extends Applet {

    // init() method
    public void init() {
        // Set the background color of the applet
        setBackground(Color.WHITE);
    }

    // paint() method
    public void paint(Graphics g) {

        // Draw a filled rectangle
        g.setColor(Color.RED);
        g.fillRect(20, 20, 100, 50);

        // Draw a filled oval
        g.setColor(Color.GREEN);
        g.fillOval(20, 80, 100, 50);

        // Draw a line
        g.setColor(Color.BLUE);
        g.drawLine(20, 150, 120, 150);

        // Draw a string
        g.setColor(Color.BLACK);
        g.drawString("Hello, Applet!", 20, 200);
    }
}