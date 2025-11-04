import java.awt.*;
import java.awt.event.*;

public class AwtCalculator extends Frame implements ActionListener {
    TextField display = new TextField();
    double first = 0; String op = null; boolean start = true;

    public AwtCalculator() {
        super("Simple Calculator");
        setLayout(new BorderLayout());
        add(display, BorderLayout.NORTH);
        Panel p = new Panel(new GridLayout(4,4));
        String[] labels = {"7","8","9","/","4","5","6","*","1","2","3","-","0",".","=","+"};
        for (String s: labels) {
            Button b = new Button(s);
            b.addActionListener(this);
            p.add(b);
        }
        add(p, BorderLayout.CENTER);
        setSize(300,400);
        addWindowListener(new WindowAdapter(){ public void windowClosing(WindowEvent e){ dispose(); } });
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if ("0123456789.".contains(cmd)) {
            if (start) { display.setText(""); start = false; }
            display.setText(display.getText() + cmd);
        } else if ("+-*/".contains(cmd)) {
            first = Double.parseDouble(display.getText());
            op = cmd; start = true;
        } else if ("=".equals(cmd)) {
            double second = Double.parseDouble(display.getText());
            double res = 0;
            switch (op) {
                case "+": res = first + second; break;
                case "-": res = first - second; break;
                case "*": res = first * second; break;
                case "/": res = second != 0 ? first / second : Double.NaN; break;
            }
            display.setText(String.valueOf(res));
            start = true;
        }
    }

    public static void main(String[] args) { new AwtCalculator(); }
}
