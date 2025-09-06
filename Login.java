import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JButton login,signup,clear;
    JTextField cardTextField;
    JPasswordField  pinTextField;
    Login() {

        setTitle("Bank Management System");
        
        setLayout(null);


        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(420, 170, 100, 100);
        add(label);

        JLabel text =new JLabel("Welcome to BMS");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setBounds(550,200,400,40);
        add(text);

        JLabel cardno =new JLabel("Card No:");
        cardno.setFont(new Font("Osward", Font.BOLD, 28));
        cardno.setBounds(475, 310, 375, 30);
        add(cardno);

        

        cardTextField =  new JTextField();
        cardTextField.setBounds(650, 310, 230, 30);
        cardTextField.setFont(new Font("Arial",Font.BOLD,14));
        add(cardTextField);

        pinTextField =  new JPasswordField();
        pinTextField.setBounds(650, 380, 230, 30);
        pinTextField.setFont(new Font("Arial", Font.BOLD, 14));
        add(pinTextField);

        JLabel pin =new JLabel("Pin:");
       pin.setFont(new Font("Osward", Font.BOLD, 28));
        pin.setBounds(470, 370, 250, 30);
        add(pin);

        login= new JButton("SIGN IN");
        login.setBounds(650,460 , 100, 30);
        login.setBackground(Color.black);
        login.setForeground(Color.white);
        login.addActionListener(this);
        add(login);

        clear= new JButton("CLEAR");
        clear.setBounds(780,460 , 100, 30);
        clear.setBackground(Color.black);
        clear.setForeground(Color.white);
        clear.addActionListener(this);
        add(clear);

        signup= new JButton("SIGN UP");
        signup.setBounds(650,510 , 230, 30);
        signup.setBackground(Color.black);
        signup.setForeground(Color.white);
        signup.addActionListener(this);
        add(signup);

        ImageIcon iii1 = new ImageIcon(ClassLoader.getSystemResource("icon/backbg.png"));
        Image iii2 = iii1.getImage().getScaledInstance(850,480,Image.SCALE_DEFAULT);
        ImageIcon iii3 = new ImageIcon(iii2);
        JLabel iiimage = new JLabel(iii3);
        iiimage.setBounds(350,160,850,480);
        
        add(iiimage);


        setSize(2000,800);
        setVisible(true);
        setLocation(0,0);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == clear){
            cardTextField.setText("");
            pinTextField.setText("");

        }
        else if (ae.getSource() == login){
            Conn c = new Conn();
            String cardno=new String(cardTextField.getText());
            String pin = new String(pinTextField.getPassword());

                String q = "select * from login where cardno = '"+cardno+"' and  pin = '"+pin+"'";
                
                try{

                    ResultSet rs = c.s.executeQuery(q);
                    if(rs.next()){

                        setVisible(false);
                        new Transaction(pin).setVisible(true);
                    }
                    else{
                        JOptionPane.showMessageDialog(null,"Incorrect Card Number or PIN");
                    }
                }

                catch(Exception e){
                    System.out.println(e);

                }

            }else if (ae.getSource() == signup){
            setVisible(false);
           new Signup1().setVisible(true);

        
    }

    }
        public static void main(String[] args) {
        new Login();
    }
}
