
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

import java.util.*;

public class Signup1 extends JFrame implements ActionListener {

    long random;
    JTextField nameTextField,fnameTextField,dobTextField,emailTextField,addressTextField,cityTextField,stateTextField,pincodeTextField;
    JButton next;
    JRadioButton male,female,married,unmarried,other; 
    Signup1() {

        setLayout(null);
        Random ran=new Random();
        random = Math.abs((ran.nextLong() % 9000L)+1000L);


        JLabel formno= new JLabel("APPLICATION FORM NO. "+random);
        formno.setFont(new Font("Raleway", Font.BOLD, 38));
        formno.setBounds(140,20,600,40);
        add(formno); 

        JLabel personalDetails= new JLabel("Page 1 : personal Details");
        personalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        personalDetails.setBounds(290,80,400,30);
        add(personalDetails); 

        JLabel name= new JLabel("Name:");
        name.setFont(new Font("Raleway", Font.BOLD, 22));
        name.setBounds(100,140,100,30);
        add(name); 

        nameTextField =new JTextField();
        nameTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        nameTextField.setBounds(300,140,400,30);
        add(nameTextField);

        JLabel fname= new JLabel("Father's Name:");
        fname.setFont(new Font("Raleway", Font.BOLD, 22));
        fname.setBounds(100,190,200,30);
        add(fname); 

        fnameTextField =new JTextField();
        fnameTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        fnameTextField.setBounds(300,190,400,30);
        add(fnameTextField);

        JLabel dob= new JLabel("Date of Birth:");
        dob.setFont(new Font("Raleway", Font.BOLD, 22));
        dob.setBounds(100,240,200,30);
        add(dob); 

        dobTextField =new JTextField();
        dobTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        dobTextField.setBounds(300,240,400,30);
        add( dobTextField);

        
        JLabel gender= new JLabel("Gender:");
        gender.setFont(new Font("Raleway", Font.BOLD, 22));
        gender.setBounds(100,290,200,30);
        add(gender); 


        male = new JRadioButton("Male");
        male.setBounds(300,290,60,30);
        male.setFont(new Font("Raleway", Font.BOLD, 14));
        male.setBackground(Color.WHITE);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(450,290,120,30);
        female.setFont(new Font("Raleway", Font.BOLD, 14));
        female.setBackground(Color.WHITE);
        add(female);
        
        ButtonGroup groupgender = new ButtonGroup();
        groupgender.add(male);
        groupgender.add(female);
        
        married = new JRadioButton("Married");
        married.setBounds(300,390,100,30);
        married.setFont(new Font("Raleway", Font.BOLD, 14));
        married.setBackground(Color.WHITE);
        add(married);

        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(450,390,100,30);
        unmarried.setFont(new Font("Raleway", Font.BOLD, 14));
        unmarried.setBackground(Color.WHITE);
        add(unmarried);

        
        other = new JRadioButton("Other");
        other.setBounds(630,390,100,30);
        other.setFont(new Font("Raleway", Font.BOLD, 14));
        other.setBackground(Color.WHITE);
        add(other);
        
        ButtonGroup groupstatus = new ButtonGroup();
        groupstatus.add(married);
        groupstatus.add(unmarried);
        groupstatus.add(other);
        
        

        JLabel email= new JLabel("Email Address:");
        email.setFont(new Font("Raleway", Font.BOLD, 22));
        email.setBounds(100,340,300,30);
        add(email); 

        emailTextField =new JTextField();
        emailTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        emailTextField.setBounds(300,340,400,30);
        add( emailTextField);

        JLabel marital= new JLabel("Marital Status:");
        marital.setFont(new Font("Raleway", Font.BOLD, 22));
        marital.setBounds(100,390,200,30);
        add(marital); 

        JLabel address= new JLabel("Address:");
        address.setFont(new Font("Raleway", Font.BOLD, 22));
        address.setBounds(100,440,200,30);
        add(address);

        addressTextField =new JTextField();
        addressTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        addressTextField.setBounds(300,440,400,30);
        add( addressTextField);
        

        JLabel city= new JLabel("City:");
        city.setFont(new Font("Raleway", Font.BOLD, 22));
        city.setBounds(100,490,200,30);
        add(city);

        cityTextField =new JTextField();
        cityTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        cityTextField.setBounds(300,490,400,30);
        add( cityTextField);

        JLabel state= new JLabel("State:");
        state.setFont(new Font("Raleway", Font.BOLD, 22));
        state.setBounds(100,540,200,30);
        add(state);

        stateTextField =new JTextField();
        stateTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        stateTextField.setBounds(300,540,400,30);
        add( stateTextField);


        JLabel pincode= new JLabel("Pin Code:");
        pincode.setFont(new Font("Raleway", Font.BOLD, 22));
        pincode.setBounds(100,590,200,30);
        add(pincode);
        
        pincodeTextField =new JTextField();
        pincodeTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        pincodeTextField.setBounds(300,590,400,30);
        add( pincodeTextField);
       

        next = new JButton("Next");
        next.setBounds(620,660,80,30);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);


        getContentPane().setBackground(Color.WHITE);

        setSize(850,800);
        setLocation(500,20);
        setVisible(true);

    }
    public void actionPerformed(ActionEvent ae){
        String formno = "" + random;
        String name = nameTextField.getText().trim();
        String fname = fnameTextField.getText().trim();
        String dob = dobTextField.getText().trim();
        String gender = null;
        if(male.isSelected()){ 
            gender = "Male";
        } else if(female.isSelected()){ 
            gender = "Female";
        }
    
        String email = emailTextField.getText().trim();
    
        String marital = null;
        if(married.isSelected()){ 
            marital = "Married";
        } else if(unmarried.isSelected()){ 
            marital = "Unmarried";
        } else if(other.isSelected()){ 
            marital = "Other";
        }
    
        String address = addressTextField.getText().trim();
        String state = stateTextField.getText().trim();
        String city = cityTextField.getText().trim();
        String pincode = pincodeTextField.getText().trim();
    
        
        if (name.equals("")) {
            JOptionPane.showMessageDialog(null, "Name is required");
            return;
        } else if (!name.matches("[a-zA-Z\\s]+")) {
            JOptionPane.showMessageDialog(null, "Invalid Name");
            return;
        }
    
        if (fname.equals("")) {
            JOptionPane.showMessageDialog(null, "Father's name is required");
            return;
        } else if (!fname.matches("[a-zA-Z\\s]+")) {
            JOptionPane.showMessageDialog(null, "Invalid Father's name");
            return;
        }
    
        if (dob.equals("")) {
            JOptionPane.showMessageDialog(null, "Date of Birth is required");
            return;
        }
        
    
        if (gender == null) {
            JOptionPane.showMessageDialog(null, "Gender is required");
            return;
        }
    
        if (email.equals("")) {
            JOptionPane.showMessageDialog(null, "Email is required");
            return;
        }
    
        if (marital == null) {
            JOptionPane.showMessageDialog(null, "Marital status is required");
            return;
        }
    
        if (address.equals("")) {
            JOptionPane.showMessageDialog(null, "Address is required");
            return;
        }
    
        if (city.equals("")) {
            JOptionPane.showMessageDialog(null, "City is required");
            return;
        }
    
        if (state.equals("")) {
            JOptionPane.showMessageDialog(null, "State is required");
            return;
        }
    
        if (pincode.equals("")) {
            JOptionPane.showMessageDialog(null, "Pin code is required");
            return;
        } else if (!pincode.matches("\\d+")) {
            JOptionPane.showMessageDialog(null, "Pin code must be numeric only");
            return;
        }
    
       
        try {
            Conn c = new Conn();
            String q1 = "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+pincode+"','"+state+"')";
            c.s.executeUpdate(q1);
    
            setVisible(false);
            new Signup2(formno).setVisible(true);
    
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    

    

     public static void main(String[] args){
        new Signup1();
    }
}
