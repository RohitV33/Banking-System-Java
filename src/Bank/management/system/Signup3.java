package Bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Signup3 extends JFrame  implements ActionListener {

    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    String formno;
     JButton submit,cancel;

     public Signup3(String formno) {
        this.formno=formno;

        setTitle("APPLICATION FORM - PAGE 3");
        setSize(850, 750);
        setLocationRelativeTo(null);
        setLayout(null);

        Color bg = new Color(232, 242, 255);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(30, 20, 80, 80);
        add(image);

        JLabel title = new JLabel("APPLICATION FORM NO.");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBounds(220, 30, 500, 40);
        add(title);

         JLabel form = new JLabel(formno);
         form.setFont(new Font("Segoe UI", Font.BOLD, 26));
         form.setBounds(530, 30, 500, 40);
         add(form);

        JLabel page3 = new JLabel("Page 3");
        page3.setFont(new Font("Segoe UI", Font.BOLD, 16));
        page3.setBounds(760, 30, 80, 30);
        add(page3);

        JLabel sub3 = new JLabel("Account Details");
        sub3.setFont(new Font("Segoe UI", Font.BOLD, 18));
        sub3.setBounds(340, 90, 300, 30);
        add(sub3);

        JLabel l1 = new JLabel("Account Type:");
        l1.setFont(new Font("Segoe UI", Font.BOLD, 18));
        l1.setBounds(100, 150, 200, 30);
        add(l1);

        r1 = new JRadioButton("Saving Account");
        r1.setFont(new Font("Segoe UI", Font.BOLD, 16));
        r1.setBounds(100, 190, 200, 30);
        r1.setBackground(bg);
        add(r1);

        r2 = new JRadioButton("Fixed Deposit Account");
        r2.setFont(new Font("Segoe UI", Font.BOLD, 16));
        r2.setBounds(350, 190, 300, 30);
        r2.setBackground(bg);
        add(r2);

        r3 = new JRadioButton("Current Account");
        r3.setFont(new Font("Segoe UI", Font.BOLD, 16));
        r3.setBounds(100, 230, 200, 30);
        r3.setBackground(bg);
        add(r3);

        r4 = new JRadioButton("Recurring Deposit Account");
        r4.setFont(new Font("Segoe UI", Font.BOLD, 16));
        r4.setBounds(350, 230, 300, 30);
        r4.setBackground(bg);
        add(r4);

        ButtonGroup bgp = new ButtonGroup();
        bgp.add(r1);
        bgp.add(r2);
        bgp.add(r3);
        bgp.add(r4);

        JLabel l4 = new JLabel("Card Number:");
        l4.setFont(new Font("Segoe UI", Font.BOLD, 18));
        l4.setBounds(100, 290, 200, 30);
        add(l4);

        JLabel l6 = new JLabel("XXXX-XXXX-XXXX-4832");
        l6.setFont(new Font("Segoe UI", Font.BOLD, 18));
        l6.setBounds(350, 290, 300, 30);
        add(l6);

        JLabel l8 = new JLabel("PIN:");
        l8.setFont(new Font("Segoe UI", Font.BOLD, 18));
        l8.setBounds(100, 340, 200, 30);
        add(l8);

        JLabel l9 = new JLabel("XXXX");
        l9.setFont(new Font("Segoe UI", Font.BOLD, 18));
        l9.setBounds(350, 340, 200, 30);
        add(l9);

        JLabel l11 = new JLabel("Services Required:");
        l11.setFont(new Font("Segoe UI", Font.BOLD, 18));
        l11.setBounds(100, 400, 250, 30);
        add(l11);

        c1 = new JCheckBox("ATM CARD");
        c1.setFont(new Font("Segoe UI", Font.BOLD, 16));
        c1.setBackground(bg);
        c1.setBounds(100, 440, 200, 30);
        add(c1);

        c2 = new JCheckBox("Internet Banking");
        c2.setFont(new Font("Segoe UI", Font.BOLD, 16));
        c2.setBackground(bg);
        c2.setBounds(350, 440, 250, 30);
        add(c2);

        c3 = new JCheckBox("Mobile Banking");
        c3.setFont(new Font("Segoe UI", Font.BOLD, 16));
        c3.setBackground(bg);
        c3.setBounds(100, 480, 250, 30);
        add(c3);

        c4 = new JCheckBox("Email Alerts");
        c4.setFont(new Font("Segoe UI", Font.BOLD, 16));
        c4.setBackground(bg);
        c4.setBounds(350, 480, 250, 30);
        add(c4);

        c5 = new JCheckBox("Cheque Book");
        c5.setFont(new Font("Segoe UI", Font.BOLD, 16));
        c5.setBackground(bg);
        c5.setBounds(100, 520, 250, 30);
        add(c5);

        c6 = new JCheckBox("E-Statement");
        c6.setFont(new Font("Segoe UI", Font.BOLD, 16));
        c6.setBackground(bg);
        c6.setBounds(350, 520, 250, 30);
        add(c6);

        c7 = new JCheckBox("I hereby declare that the above entered details are correct to the best of my knowledge");
        c7.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        c7.setBackground(bg);
        c7.setBounds(100, 570, 650, 30);
        add(c7);

        submit = new JButton("Submit");
        submit.setFont(new Font("Segoe UI", Font.BOLD, 16));
        submit.setBounds(250, 620, 120, 40);
        submit.setBackground(new Color(0, 120, 215));
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        cancel = new JButton("Cancel");
        cancel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        cancel.setBounds(400, 620, 120, 40);
        cancel.setBackground(new Color(220, 53, 69));
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        getContentPane().setBackground(bg);
        setVisible(true);
    }

     @Override
     public void actionPerformed(ActionEvent e) {

          String atype = null;

          if (r1.isSelected()) {
               atype = "Saving Account";
          } else if (r2.isSelected()) {
               atype = "Fixed Deposit Account";
          } else if (r3.isSelected()) {
               atype = "Current Account";
          } else if (r4.isSelected()) {
               atype = "Recurring Deposit Account";
          }


          Random ran = new Random();
          long first7 = (ran.nextLong() % 90000000L) + 140996300000000L;
          String cardno = "" + Math.abs(first7);
          long first3 = (ran.nextLong() % 9000L) + 1000L;
          String pin = "" + Math.abs(first3);
          String fac = "";
          if (c1.isSelected()) {
               fac += "ATM CARD";
          }
          if (c2.isSelected()) {
               fac += ", Internet Banking";
          }
          if (c3.isSelected()) {
               fac += ", Mobile Banking";
          }
          if (c4.isSelected()) {
               fac += ", Email Alerts";
          }
          if (c5.isSelected()) {
               fac += ", Cheque Book";
          }
          if (c6.isSelected()) {
               fac += ", E-Statement";
          }
          try {
               if (e.getSource() == submit) {
                    if (atype == null || atype.equals("")) {
                         JOptionPane.showMessageDialog(this, "Please select Account Type");
                    } else {
                         Conn c1 = new Conn();
                         String query = "insert into signup3 values('" +
                                 formno + "','" +
                                 atype + "','" +
                                 cardno + "','" +
                                 pin + "','" +
                                 fac + "')";
                         String q2="insert into login values('"+formno+"','"+cardno+"','"+pin+"')";
                         c1.statement.executeUpdate(query);
                         c1.statement.executeUpdate(q2);
                         JOptionPane.showMessageDialog(this, "Card Number: " + cardno + "\nPIN: " + pin);
                         new Deposit(pin);
                         setVisible(false);
                    }
               }
               else if (e.getSource()==cancel){
                    System.exit(0);
               }
          } catch (Exception ex) {
               ex.printStackTrace();
          }
     }

    public static void main(String[] args) {
        new Signup3(" ");
    }
}