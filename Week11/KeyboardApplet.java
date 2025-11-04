import java.applet.Applet;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// <applet code="KeyboardApplet" width="400" height="200"></applet>
public class KeyboardApplet extends Applet {
    private String last = "Type something...";
    public void init() {
        addKeyListener(new KeyAdapter(){
            public void keyTyped(KeyEvent e){
                last = "You typed: " + e.getKeyChar();
                repaint();
            }
        });
        setFocusable(true);
        requestFocus();
    }
    public void paint(Graphics g){
        g.drawString(last, 50, 100);
    }
}
