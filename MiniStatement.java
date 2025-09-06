import javax.swing.*;
import java.awt.*;
import java.sql.ResultSet;

public class MiniStatement extends JFrame {

    MiniStatement(String pin) {

        setTitle("Mini Statement");

        
        
        setLayout(null);

       
        
        JLabel mini = new JLabel();
        mini.setBounds(20, 140, 400, 200);
        add(mini);

        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150, 20, 100, 20);
        add(bank);

        JLabel card = new JLabel();
        card.setBounds(20, 80, 300, 20);
        add(card);

        JLabel balance = new JLabel();
        balance.setBounds(20, 400, 300, 20);
        add(balance);

        
        
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from login where pin = '" + pin + "'");
            if (rs.next()) {
                String cardnumber = rs.getString("cardno");
                card.setText("Card No: " + cardnumber.substring(0, 4) + "XXXXXXXX" + cardnumber.substring(12));
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        
        
        try {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select * from bank where pin = '" + pin + "'");

            int bal = 0;
            StringBuilder statementText = new StringBuilder();
            statementText.append("<html>");

            while (rs.next()) {
                statementText.append(rs.getString("date") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +
                        rs.getString("type") + "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +
                        rs.getString("amount") + "<br><br>");

                if (rs.getString("type").equals("Deposit")) {
                    bal += Integer.parseInt(rs.getString("amount"));
                } else {
                    bal -= Integer.parseInt(rs.getString("amount"));
                }
            }

            statementText.append("</html>");
            mini.setText(statementText.toString());

            balance.setText("Your current account Balance is Rs " + bal);

        } catch (Exception e) {
            System.out.println(e);
        }

        
        
        setSize(400, 600);
        setLocation(20, 20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MiniStatement(""); 
        
    }
}
