package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Patient_update extends JFrame {

    Patient_update() {

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 940, 490);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/updated.png"));
        Image image = i1.getImage().getScaledInstance(300, 300, Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(image);
        JLabel label = new JLabel(i2);
        label.setBounds(500, 60, 300, 300);
        panel.add(label);

        JLabel jLabel = new JLabel("UPDATE PATIENT DETAILS");
        jLabel.setBounds(124, 11, 300, 25);
        jLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        jLabel.setForeground(Color.WHITE);
        panel.add(jLabel);

        JLabel jLabel1 = new JLabel("NAME :");
        jLabel1.setBounds(25, 88, 80, 14);
        jLabel1.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(jLabel1);

        Choice choice = new Choice();
        choice.setBounds(248, 85, 150, 25);
        panel.add(choice);

        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM PATIENT_INFO");
            while (resultSet.next()) {
                choice.add(resultSet.getString("NAME"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel jLabel2 = new JLabel("ROOM NUMBER :");
        jLabel2.setBounds(25, 129, 150, 14);
        jLabel2.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(jLabel2);

        JTextField jTextFieldR = new JTextField();
        jTextFieldR.setBounds(250, 129, 139, 20);
        panel.add(jTextFieldR);

        JLabel jLabel3 = new JLabel("IN-TIME :");
        jLabel3.setBounds(25, 174, 80, 14);
        jLabel3.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(jLabel3);

        JTextField jTextFieldIN = new JTextField();
        jTextFieldIN.setBounds(248, 174, 140, 20);
        panel.add(jTextFieldIN);

        JLabel jLabel4 = new JLabel("AMOUNT PAID (Rs) :");
        jLabel4.setBounds(25, 216, 180, 14);
        jLabel4.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(jLabel4);

        JTextField jTextFieldAMOUNT = new JTextField();
        jTextFieldAMOUNT.setBounds(248, 216, 140, 20);
        panel.add(jTextFieldAMOUNT);

        JLabel jLabel5 = new JLabel("PENDING AMOUNT (Rs) :");
        jLabel5.setBounds(25, 261, 200, 14);
        jLabel5.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(jLabel5);

        JTextField jTextFieldPENDING = new JTextField();
        jTextFieldPENDING.setBounds(248, 261, 140, 20);
        panel.add(jTextFieldPENDING);

        JButton CHECK = new JButton("CHECK");
        CHECK.setBounds(280, 378, 100, 30);
        CHECK.setBackground(Color.BLACK);
        CHECK.setForeground(Color.WHITE);
        panel.add(CHECK);

        CHECK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = choice.getSelectedItem();
                String Q = "SELECT * FROM PATIENT_INFO WHERE NAME ='" + id + "'";
                try {
                    conn c = new conn();
                    ResultSet resultSet = c.statement.executeQuery(Q);
                    while (resultSet.next()) {
                        jTextFieldR.setText(resultSet.getString("ROOM_NUMBER"));
                        jTextFieldIN.setText(resultSet.getString("TIME"));
                        jTextFieldAMOUNT.setText(resultSet.getString("DEPOSITE"));
                    }

                    ResultSet resultSet1 = c.statement.executeQuery(
                            "SELECT * FROM ROOM WHERE ROOM_NO = '" + jTextFieldR.getText() + "'");
                    while (resultSet1.next()) {
                        String price = resultSet1.getString("PRICE");
                        int pending = Integer.parseInt(price) - Integer.parseInt(jTextFieldAMOUNT.getText());
                        jTextFieldPENDING.setText(String.valueOf(pending));
                    }
                } catch (Exception E) {
                    E.printStackTrace();
                }
            }
        });


        JButton B3 = new JButton("BACK");
        B3.setBounds(400,380,100,30);
        B3 .setForeground(Color.WHITE);
        B3 .setBackground(Color.BLACK);
        panel.add(B3);
        B3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        JButton update = new JButton("UPDATE");
        update.setBounds(160,378,100,30);
        update.setForeground(Color.WHITE);
        update.setBackground(Color.BLACK);
        panel.add(update);
        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try{
                    conn c = new conn();
                    String q=choice.getSelectedItem();
                    String room = jTextFieldR.getText();
                    String time = jTextFieldIN.getText();
                    String amount = jTextFieldAMOUNT.getText();
                    c.statement.executeUpdate("Update PATIENT_INFO set ROOM_NUMBER='"+room+"', TIME = '"+time+"',DEPOSITE='"+amount+"'");
                    JOptionPane.showMessageDialog(null,"UPDATED SUCCESSFULLY");
                    setVisible(false);
                }catch (Exception d){
                    d.printStackTrace();
                }


                setVisible(false);
            }
        });



        setUndecorated(true);
        setSize(950, 500);
        setLayout(null);
        setLocation(400, 250);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Patient_update();
    }
}
