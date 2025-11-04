import java.applet.Applet;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// <applet code="MouseApplet" width="400" height="200"></applet>
public class MouseApplet extends Applet {
    private int x=50, y=50;
    public void init() {
        addMouseListener(new MouseAdapter(){
            public void mouseClicked(MouseEvent e){
                x = e.getX(); y = e.getY();
                repaint();
            }
        });
    }
    public void paint(Graphics g){
        g.drawString("Click to move text here", x, y);
    }
}
