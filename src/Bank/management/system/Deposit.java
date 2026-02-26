package Bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;

public class Deposit extends JFrame implements ActionListener {
    String pin;

    TextField  textField;

    JButton b1,b2;

    Deposit(String pin){
        this.pin=pin;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm3.png"));
        JLabel l3 = new JLabel(i1);
        l3.setBounds(0, 0, 1500, 1000);
        add(l3);

        JLabel label1= new JLabel("ENTER AMOUNT YOU WANT TO DEPOSIT");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System",Font.BOLD,16));
        label1.setBounds(380,180,400,35);
        l3.add(label1);

        textField= new TextField();
        textField.setBackground(new Color(65,125,128));
        textField.setForeground(Color.WHITE);
        textField.setBounds(380,230,320,25);
        textField.setFont(new Font("Segoe UI", Font.BOLD, 22));
        l3.add(textField);

        b1 = new JButton("DEPOSIT");
        b1.setBounds(660, 425, 160, 38);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.setFocusPainted(false);
        b1.addActionListener(this);
        l3.add(b1);

        b2= new JButton("BACK");
        b2.setBounds(660, 483, 160, 38);
        b2.setBackground(new Color(65,125,128));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        b2.setFocusPainted(false);
        l3.add(b2);


        setLayout(null);
        setSize(1500,1000);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try{
            String amount = textField.getText();
            Date date = new Date();
            if (e.getSource() == b1) {
                if (textField.getText().equals("")) {
                    JOptionPane.showMessageDialog( null,"Please enter the Amount you want to Deposit");
                } else {
                    Conn c = new Conn();
                    c.statement.executeUpdate("INSERT INTO bank (pin, date, type, amount) VALUES ('" + pin + "','" + date + "','Deposit','" + amount + "')" );
                    JOptionPane.showMessageDialog(null, "Rs. " + amount + " Deposited Successfully");
                    setVisible(false);
                    new main_Class(pin);
                }
            } else if (e.getSource() == b2) {
                setVisible(false);
                new  main_Class(pin);
            }
        }catch (Exception E){
            E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Deposit("1234");
    }
}
