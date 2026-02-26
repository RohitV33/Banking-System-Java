package Bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class BalanceEnquiry extends JFrame implements ActionListener {

    String pin;
    JLabel label2;
    JButton b1;

    BalanceEnquiry(String pin){
        this.pin = pin;

        int balance = 0;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/atm3.png"));
        JLabel l3 = new JLabel(i1);
        l3.setBounds(0, 0, 1500, 1000);
        l3.setLayout(null);
        add(l3);

        JLabel label1 = new JLabel("Your Current Balance is");
        label1.setForeground(Color.WHITE);
        label1.setFont(new Font("System", Font.BOLD, 16));
        label1.setBounds(430,180,700,35);
        l3.add(label1);



        label2 = new JLabel("Rs. " + balance);
        label2.setForeground(Color.WHITE);
        label2.setFont(new Font("System", Font.BOLD, 16));
        label2.setBounds(430,220,400,35);
        l3.add(label2);

        b1 = new JButton("BACK");
        b1.setBounds(660, 483, 160, 38);
        b1.setBackground(new Color(65,125,128));
        b1.setForeground(Color.WHITE);
        b1.setFocusPainted(false);
        b1.addActionListener(this);
        l3.add(b1);

        try {
            Conn c = new Conn();
            ResultSet rs = c.statement.executeQuery(
                    "select * from bank where pin = '"+pin+"'");
            while (rs.next()) {
                if (rs.getString("type").equalsIgnoreCase("Deposit")) {
                    balance += Integer.parseInt(rs.getString("amount"));
                } else {
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        label2.setText("Rs. " + balance);

        setLayout(null);
        setSize(1550,1080);
        setLocation(0,0);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new main_Class(pin);
    }

    public static void main(String[] args) {

        new BalanceEnquiry("");
    }
}