package RMI.GUICal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.rmi.Naming;

public class Client extends JFrame implements ActionListener {

    JTextField t1, t2, result;
    JButton add, sub, mul, div;

    Calculator cal;

    Client() {

        setTitle("RMI Calculator");

        setLayout(new GridLayout(6, 2));

        add(new JLabel("First Number"));
        t1 = new JTextField();
        add(t1);

        add(new JLabel("Second Number"));
        t2 = new JTextField();
        add(t2);

        add = new JButton("Add");
        sub = new JButton("Sub");
        mul = new JButton("Mul");
        div = new JButton("Div");

        add(add);
        add(sub);
        add(mul);
        add(div);

        add(new JLabel("Result"));
        result = new JTextField();
        add(result);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        try {
            cal = (Calculator) Naming.lookup("rmi://localhost/CalculatorService");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }

        setSize(300, 250);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        try {

            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());

            double ans = 0;

            if (e.getSource() == add)
                ans = cal.add(a, b);

            if (e.getSource() == sub)
                ans = cal.sub(a, b);

            if (e.getSource() == mul)
                ans = cal.mul(a, b);

            if (e.getSource() == div)
                ans = cal.div(a, b);

            result.setText(String.valueOf(ans));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex);
        }
    }

    public static void main(String args[]) {

        new Client();

    }
}
