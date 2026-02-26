package Bank.management.system;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class Signup extends JFrame implements ActionListener {

    JTextField textName, textFname, textEmail, textAdd, textCity, textPin, textState;
    JRadioButton r1, r2, m1, m2, m3;
    JButton next;
    JDateChooser datechooser;

    Random ran = new Random();
    long first4 = 1000 + ran.nextInt(9000);
    String first = String.valueOf(first4);

    Signup() {

        setTitle("APPLICATION FORM");
        setSize(850, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        /* ================= HEADER ================= */
        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBounds(0, 0, 850, 120);
        header.setBackground(new Color(33,150,243));
        add(header);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icon/bank.png"));
        Image i2 = i1.getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(20, 20, 80, 80);
        header.add(image);

        JLabel label1 = new JLabel("APPLICATION FORM NO. " + first, JLabel.CENTER);
        label1.setBounds(120, 20, 600, 35);
        label1.setFont(new Font("Segoe UI", Font.BOLD, 26));
        label1.setForeground(Color.WHITE);
        header.add(label1);

        JLabel label2 = new JLabel("Page 1");
        label2.setBounds(400, 55, 100, 25);
        label2.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label2.setForeground(Color.WHITE);
        header.add(label2);

        JLabel label3 = new JLabel("Personal Details", JLabel.CENTER);
        label3.setBounds(0, 80, 850, 30);
        label3.setFont(new Font("Segoe UI", Font.BOLD, 18));
        label3.setForeground(Color.WHITE);
        header.add(label3);

        /* ================= FORM PANEL ================= */
        JPanel formPanel = new JPanel();
        formPanel.setLayout(null);
        formPanel.setBounds(0, 120, 850, 680);
        formPanel.setBackground(new Color(245,248,250));
        add(formPanel);

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 16);
        Font inputFont = new Font("Segoe UI", Font.PLAIN, 15);

        // Name
        JLabel labelName = new JLabel("Name:");
        labelName.setBounds(120, 40, 150, 30);
        labelName.setFont(labelFont);
        formPanel.add(labelName);

        textName = new JTextField();
        textName.setBounds(300, 40, 400, 30);
        textName.setFont(inputFont);
        formPanel.add(textName);

        // Father's Name
        JLabel labelFname = new JLabel("Father's Name:");
        labelFname.setBounds(120, 90, 150, 30);
        labelFname.setFont(labelFont);
        formPanel.add(labelFname);

        textFname = new JTextField();
        textFname.setBounds(300, 90, 400, 30);
        textFname.setFont(inputFont);
        formPanel.add(textFname);

        // Gender
        JLabel labelG = new JLabel("Gender:");
        labelG.setBounds(120, 140, 150, 30);
        labelG.setFont(labelFont);
        formPanel.add(labelG);

        r1 = new JRadioButton("Male");
        r1.setBounds(300, 140, 80, 30);
        r1.setBackground(formPanel.getBackground());
        formPanel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setBounds(400, 140, 100, 30);
        r2.setBackground(formPanel.getBackground());
        formPanel.add(r2);

        ButtonGroup bgGender = new ButtonGroup();
        bgGender.add(r1);
        bgGender.add(r2);

        // DOB
        JLabel dob = new JLabel("Date of Birth:");
        dob.setBounds(120, 190, 150, 30);
        dob.setFont(labelFont);
        formPanel.add(dob);

        datechooser = new JDateChooser();
        datechooser.setBounds(300, 190, 400, 30);
        datechooser.setDateFormatString("dd-MM-yyyy");
        formPanel.add(datechooser);

        // Email
        JLabel labelEmail = new JLabel("Email:");
        labelEmail.setBounds(120, 240, 150, 30);
        labelEmail.setFont(labelFont);
        formPanel.add(labelEmail);

        textEmail = new JTextField();
        textEmail.setBounds(300, 240, 400, 30);
        textEmail.setFont(inputFont);
        formPanel.add(textEmail);

        // Marital Status
        JLabel labelMs = new JLabel("Marital Status:");
        labelMs.setBounds(120, 290, 150, 30);
        labelMs.setFont(labelFont);
        formPanel.add(labelMs);

        m1 = new JRadioButton("Married");
        m1.setBounds(300, 290, 100, 30);
        m1.setBackground(formPanel.getBackground());
        formPanel.add(m1);

        m2 = new JRadioButton("Unmarried");
        m2.setBounds(420, 290, 120, 30);
        m2.setBackground(formPanel.getBackground());
        formPanel.add(m2);

        m3 = new JRadioButton("Other");
        m3.setBounds(560, 290, 80, 30);
        m3.setBackground(formPanel.getBackground());
        formPanel.add(m3);

        ButtonGroup bgMarital = new ButtonGroup();
        bgMarital.add(m1);
        bgMarital.add(m2);
        bgMarital.add(m3);

        // Address
        JLabel labelAdd = new JLabel("Address:");
        labelAdd.setBounds(120, 340, 150, 30);
        labelAdd.setFont(labelFont);
        formPanel.add(labelAdd);

        textAdd = new JTextField();
        textAdd.setBounds(300, 340, 400, 30);
        textAdd.setFont(inputFont);
        formPanel.add(textAdd);

        // City
        JLabel labelCity = new JLabel("City:");
        labelCity.setBounds(120, 390, 150, 30);
        labelCity.setFont(labelFont);
        formPanel.add(labelCity);

        textCity = new JTextField();
        textCity.setBounds(300, 390, 400, 30);
        textCity.setFont(inputFont);
        formPanel.add(textCity);

        // Pin
        JLabel labelPin = new JLabel("Pin Code:");
        labelPin.setBounds(120, 440, 150, 30);
        labelPin.setFont(labelFont);
        formPanel.add(labelPin);

        textPin = new JTextField();
        textPin.setBounds(300, 440, 400, 30);
        textPin.setFont(inputFont);
        formPanel.add(textPin);

        // State
        JLabel labelState = new JLabel("State:");
        labelState.setBounds(120, 490, 150, 30);
        labelState.setFont(labelFont);
        formPanel.add(labelState);

        textState = new JTextField();
        textState.setBounds(300, 490, 400, 30);
        textState.setFont(inputFont);
        formPanel.add(textState);

        // Next Button
        next = new JButton("Next →");
        next.setBounds(620, 570, 90, 35);
        next.setBackground(new Color(33,150,243));
        next.setForeground(Color.WHITE);
        next.setFocusPainted(false);
        next.addActionListener(this);
        formPanel.add(next);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String formno=first;
        String name= textName.getText();
        String fname= textFname.getText();
        String dob= ((JTextField) datechooser.getDateEditor().getUiComponent()).getText();
        String  gender=null;
        if(r1.isSelected()){
            gender="male";
        }
        else if (r2.isSelected()){
            gender="Female";
        }
        String email= textEmail.getText();
        String marital= null;
        if (m1.isSelected()){
            marital="Married";
        }
        else if (m2.isSelected()){
            marital= "Unmarried";
        }
        else if (m3.isSelected()){
            marital="Other";
        }
        String address= textAdd.getText();
        String city= textCity.getText();
        String pin=textPin.getText();
        String state=textState.getText();

        try{
            if (textName.getText().equals("")){
                JOptionPane.showMessageDialog(null,"Fill all the fields");

            }else {
                Conn con1 = new Conn();
                String q = "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pin+"','"+state+"')";
                con1.statement.executeUpdate(q);
                new Signup2(formno);
                setVisible(false);

            }

        }
        catch (Exception E){
             E.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup();
    }
}