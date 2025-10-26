import java.awt.*;
import java.awt.event.*;
import javax.swing.*;     

 class CalculatorApp extends JFrame implements ActionListener {

   
    JTextField display;          
    JButton[] numberButtons;     
    JButton[] functionButtons;   
    JButton addBtn, subBtn, mulBtn, divBtn, eqBtn, clrBtn, decBtn;
    JPanel panel;                

    Font font = new Font("Arial", Font.BOLD, 20);

    double num1 = 0, num2 = 0, result = 0;
    char operator;

    
    CalculatorApp() {

        setTitle("Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); 

        display = new JTextField();
        display.setBounds(50, 40, 300, 50);
        display.setFont(font);
        display.setEditable(false);
        add(display);

        addBtn = new JButton("+");
        subBtn = new JButton("-");
        mulBtn = new JButton("*");
        divBtn = new JButton("/");
        decBtn = new JButton(".");
        eqBtn = new JButton("=");
        clrBtn = new JButton("C");

        functionButtons = new JButton[]{addBtn, subBtn, mulBtn, divBtn, decBtn, eqBtn, clrBtn};

        for (JButton btn : functionButtons) {
            btn.addActionListener(this);
            btn.setFont(font);
            btn.setFocusable(false);
        }


        numberButtons = new JButton[10];
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(font);
            numberButtons[i].setFocusable(false);
        }

        panel = new JPanel();
        panel.setBounds(50, 120, 300, 300);
        panel.setLayout(new GridLayout(4, 4, 10, 10)); 

 
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(addBtn);

        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subBtn);

        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(mulBtn);

        panel.add(decBtn);
        panel.add(numberButtons[0]);
        panel.add(eqBtn);
        panel.add(divBtn);

        add(panel);

        clrBtn.setBounds(150, 430, 100, 30);
        add(clrBtn);

        setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                display.setText(display.getText() + i);
            }
        }

        if (e.getSource() == decBtn) {
            display.setText(display.getText() + ".");
        }

        if (e.getSource() == addBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '+';
            display.setText("");
        }

        if (e.getSource() == subBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '-';
            display.setText("");
        }

        if (e.getSource() == mulBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '*';
            display.setText("");
        }

        if (e.getSource() == divBtn) {
            num1 = Double.parseDouble(display.getText());
            operator = '/';
            display.setText("");
        }

        if (e.getSource() == eqBtn) {
            num2 = Double.parseDouble(display.getText());
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': 
                    if (num2 == 0)
                        display.setText("Error");
                    else
                        result = num1 / num2;
                    break;
            }
            display.setText(String.valueOf(result));
            num1 = result;
        }

        if (e.getSource() == clrBtn) {
            display.setText("");
        }
    }


    public static void main(String[] args) {
        new CalculatorApp();
    }
}
