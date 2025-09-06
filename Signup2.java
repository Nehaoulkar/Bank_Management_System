import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class Signup2 extends JFrame implements ActionListener {

    JTextField panTextField, aadharTextField;
    JButton next;
    JRadioButton r1, r2, e1, e2;
    JComboBox<String> religion, occupation, category, education, income;

    String formno;

    Signup2(String formno) {
        this.formno = formno;
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");

        JLabel additionalDetails = new JLabel("Page 2 : Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);

        
        JLabel relLabel = new JLabel("Religion:");
        relLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        relLabel.setBounds(100, 140, 200, 30);
        add(relLabel);

        String[] valReligion = {"Select", "Hindu", "Muslim", "Sikh", "Christian", "Other"};
        religion = new JComboBox<>(valReligion);
        religion.setFont(new Font("Raleway", Font.BOLD, 14));
        religion.setBounds(300, 140, 400, 30);
        add(religion);

        
        JLabel catLabel = new JLabel("Category:");
        catLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        catLabel.setBounds(100, 190, 200, 30);
        add(catLabel);

        String[] valCategory = {"Select ", "General", "OBC", "SC", "ST", "Other"};
        category = new JComboBox<>(valCategory);
        category.setFont(new Font("Raleway", Font.BOLD, 14));
        category.setBounds(300, 190, 400, 30);
        add(category);

        
        JLabel incomeLabel = new JLabel("Income:");
        incomeLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        incomeLabel.setBounds(100, 240, 200, 30);
        add(incomeLabel);

        String[] valIncome = {"Select", "Null", "<1,50,000", "<2,50,000", "5,00,000", "Up to 10,00,000", "Above 10,00,000"};
        income = new JComboBox<>(valIncome);
        income.setFont(new Font("Raleway", Font.BOLD, 14));
        income.setBounds(300, 240, 400, 30);
        add(income);

        
        JLabel eduLabel = new JLabel("Educational:");
        eduLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        eduLabel.setBounds(100, 290, 200, 30);
        add(eduLabel);

        String[] valEducation = {"Select", "Non-Graduate", "Graduate", "Post-Graduate", "Doctorate", "Others"};
        education = new JComboBox<>(valEducation);
        education.setFont(new Font("Raleway", Font.BOLD, 14));
        education.setBounds(300, 290, 400, 30);
        add(education);

        
        JLabel occLabel = new JLabel("Occupation:");
        occLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        occLabel.setBounds(100, 340, 200, 30);
        add(occLabel);

        String[] valOccupation = {"Select", "Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
        occupation = new JComboBox<>(valOccupation);
        occupation.setFont(new Font("Raleway", Font.BOLD, 14));
        occupation.setBounds(300, 340, 400, 30);
        add(occupation);

        
        JLabel panLabel = new JLabel("PAN Number:");
        panLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        panLabel.setBounds(100, 390, 200, 30);
        add(panLabel);

        panTextField = new JTextField();
        panTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        panTextField.setBounds(300, 390, 400, 30);
        add(panTextField);

       
        JLabel aadharLabel = new JLabel("Aadhar Number:");
        aadharLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        aadharLabel.setBounds(100, 440, 200, 30);
        add(aadharLabel);

        aadharTextField = new JTextField();
        aadharTextField.setFont(new Font("Raleway", Font.BOLD, 14));
        aadharTextField.setBounds(300, 440, 400, 30);
        add(aadharTextField);

        
        JLabel seniorLabel = new JLabel("Senior Citizen:");
        seniorLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        seniorLabel.setBounds(100, 490, 200, 30);
        add(seniorLabel);

        r1 = new JRadioButton("Yes");
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        r1.setBackground(Color.WHITE);
        r1.setBounds(350, 490, 100, 30);
        add(r1);

        r2 = new JRadioButton("No");
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        r2.setBackground(Color.WHITE);
        r2.setBounds(460, 490, 100, 30);
        add(r2);

        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(r1);
        seniorGroup.add(r2);

        
        JLabel existingLabel = new JLabel("Existing Account:");
        existingLabel.setFont(new Font("Raleway", Font.BOLD, 22));
        existingLabel.setBounds(100, 540, 250, 30);
        add(existingLabel);

        e1 = new JRadioButton("Yes");
        e1.setFont(new Font("Raleway", Font.BOLD, 14));
        e1.setBackground(Color.WHITE);
        e1.setBounds(350, 540, 100, 30);
        add(e1);

        e2 = new JRadioButton("No");
        e2.setFont(new Font("Raleway", Font.BOLD, 14));
        e2.setBackground(Color.WHITE);
        e2.setBounds(460, 540, 100, 30);
        add(e2);

        ButtonGroup existingGroup = new ButtonGroup();
        existingGroup.add(e1);
        existingGroup.add(e2);

      
        next = new JButton("Next");
        next.setBounds(620, 660, 80, 30);
        next.setFont(new Font("Raleway", Font.BOLD, 14));
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        add(next);

        getContentPane().setBackground(Color.WHITE);
        setSize(850, 800);
        setLocation(500, 20);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        String rel = (String) religion.getSelectedItem();
        String cate = (String) category.getSelectedItem();
        String inc = (String) income.getSelectedItem();
        String edu = (String) education.getSelectedItem();
        String occ = (String) occupation.getSelectedItem();
        String pan = panTextField.getText().trim();
        String aadhar = aadharTextField.getText().trim();
        String scitizen = r1.isSelected() ? "Yes" : r2.isSelected() ? "No" : "";
        String eAccount = e1.isSelected() ? "Yes" : e2.isSelected() ? "No" : "";

        if (rel.equals("Select") || cate.equals("Select") || inc.equals("Select") ||
            edu.equals("Select") || occ.equals("Select") ||
            scitizen.isEmpty() || eAccount.isEmpty() || pan.isEmpty() || aadhar.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Please fill all the required fields correctly.");
            return;
        }

        if (!aadhar.matches("\\d{12}")) {
            JOptionPane.showMessageDialog(null, "Aadhar number must be 12 digits numeric only.");
            return;
        }

        if (!pan.matches("\\d{12}")) {
            JOptionPane.showMessageDialog(null, "Pan number must be 12 digitsF.");
            return;
        }
        try {
            Conn c = new Conn();
            String q1 = "INSERT INTO signup2 VALUES ('" + formno + "', '" + rel + "', '" + cate + "', '" + inc + "', '" + edu + "', '" + occ + "', '" + pan + "', '" + aadhar + "', '" + scitizen + "', '" + eAccount + "')";
            c.s.executeUpdate(q1);
            setVisible(false);
            new Signup3(formno).setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Signup2("");
    }
}
