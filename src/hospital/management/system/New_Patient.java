package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class New_Patient extends JFrame implements ActionListener {

    JComboBox comboBox;
    JTextField textFieldNumber, textName, textFielDisease, textFieldDeposite;
    JRadioButton r1, r2;
    Choice c1;
    JLabel date;
    JButton b1, b2;

    New_Patient() {
        JPanel panel = new JPanel();
        panel.setBounds(10, 10, 840, 540);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/patient.png"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(500, 150, 200, 200);
        panel.add(label);


        JLabel labelname = new JLabel("NEW PATIENT FROM");
        labelname.setBounds(118, 11, 260, 53);
        labelname.setFont(new Font("Tahoma", Font.BOLD, 20));
        panel.add(labelname);


        JLabel labelId = new JLabel("ID :");
        labelId.setBounds(35, 76, 200, 14);
        labelId.setFont(new Font("Tahoma", Font.BOLD, 15));
        labelId.setForeground(Color.WHITE);
        panel.add(labelId);


        comboBox = new JComboBox(new String[]{"Aadhar Card", "Voter ID", "Driving Licence", "Passport"});
        comboBox.setBounds(271, 73, 150, 20);
        comboBox.setBackground(new Color(3, 45, 48));
        comboBox.setFont(new Font("Tahoma", Font.BOLD, 15));
        panel.add(comboBox);

        JLabel labelNumber = new JLabel("NUMBER :");
        labelNumber.setBounds(35, 111, 200, 14);
        labelNumber.setFont(new Font("Tahoma", Font.BOLD, 15));
        labelNumber.setForeground(Color.WHITE);
        panel.add(labelNumber);

        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(271, 111, 150, 20);
        panel.add(textFieldNumber);


        JLabel labelName = new JLabel("NAME :");
        labelName.setBounds(35, 151, 200, 14);
        labelName.setFont(new Font("Tahoma", Font.BOLD, 15));
        labelName.setForeground(Color.WHITE);
        panel.add(labelName);

        textName = new JTextField();
        textName.setBounds(271, 151, 150, 20);
        panel.add(textName);

        JLabel labelGender = new JLabel("GENDER :");
        labelGender.setBounds(35, 191, 200, 14);
        labelGender.setFont(new Font("Tahoma", Font.BOLD, 15));
        labelGender.setForeground(Color.WHITE);
        panel.add(labelGender);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Tahoma", Font.BOLD, 14));
        r1.setForeground(Color.WHITE);
        r1.setBackground(new Color(109, 164, 170));
        r1.setBounds(271, 191, 80, 15);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Tahoma", Font.BOLD, 14));
        r2.setForeground(Color.WHITE);
        r2.setBackground(new Color(109, 164, 170));
        r2.setBounds(350, 191, 80, 15);
        panel.add(r2);


        JLabel labelDisease = new JLabel("DISEASE :");
        labelDisease.setBounds(35, 231, 200, 14);
        labelDisease.setFont(new Font("Tahoma", Font.BOLD, 15));
        labelDisease.setForeground(Color.WHITE);
        panel.add(labelDisease);

        textFielDisease = new JTextField();
        textFielDisease.setBounds(271, 231, 150, 20);
        panel.add(textFielDisease);


        JLabel labelRoom = new JLabel("ROOM :");
        labelRoom.setBounds(35, 274, 200, 14);
        labelRoom.setFont(new Font("Tahoma", Font.BOLD, 15));
        labelRoom.setForeground(Color.WHITE);
        panel.add(labelRoom);

        // ROOM CHOICE //

        c1 = new Choice();
        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("select * from ROOM");
            while (resultSet.next()) {
                c1.add(resultSet.getString("ROOM_NO"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        c1.setBounds(271, 274, 150, 20);
        c1.setFont(new Font("Tahoma", Font.BOLD, 14));
        c1.setForeground(Color.WHITE);
        c1.setBackground(new Color(3, 45, 48));
        panel.add(c1);


        JLabel labelDate = new JLabel("TIME :");
        labelDate.setBounds(35, 316, 200, 14);
        labelDate.setFont(new Font("Tahoma", Font.BOLD, 15));
        labelDate.setForeground(Color.WHITE);
        panel.add(labelDate);

        Date date1 = new Date();
        date = new JLabel("" + date1);
        date.setBounds(271, 316, 250, 14);
        date.setForeground(Color.WHITE);
        date.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(date);


        JLabel labelDeposite = new JLabel("DEPOSITE :");
        labelDeposite.setBounds(35, 359, 200, 17);
        labelDeposite.setFont(new Font("Tahoma", Font.BOLD, 15));
        labelDeposite.setForeground(Color.WHITE);
        panel.add(labelDeposite);


        textFieldDeposite = new JTextField();
        textFieldDeposite.setBounds(271, 359, 150, 20);
        panel.add(textFieldDeposite);

        b1 = new JButton("ADD");
        b1.setBounds(100, 430, 120, 30);
        b1.setBackground(Color.white);
        b1.addActionListener(this);
        panel.add(b1);


        b2 = new JButton("BACK");
        b2.setBounds(260, 430, 120, 30);
        b2.setBackground(Color.white);
        b2.addActionListener(this);
        panel.add(b2);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);

        setSize(850, 550);
        setLayout(null);
        setLocation(300, 250);
        setVisible(true);

    }


    public static void main(String[] args) {
        new New_Patient();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            conn c = new conn();
            String radioBTN = null;
            if (r1.isSelected()) {
                radioBTN = "Male";
            } else if (r2.isSelected()) {
                radioBTN = "Female";
            }

            String s1 = (String) comboBox.getSelectedItem();  // ID Type
            String s2 = textFieldNumber.getText();            // Number
            String s3 = textName.getText();                   // Name
            String s4 = radioBTN;                             // Gender
            String s5 = textFielDisease.getText();            // Disease
            String s6 = c1.getSelectedItem();                 // Room No
            String s7 = date.getText();                       // Time
            String s8 = textFieldDeposite.getText();          // Deposit

            try {
                // INSERT PATIENT
                String q = "INSERT INTO PATIENT_INFO (ID, NUMBER, NAME, GENDER, PATIENT_DISEASE, ROOM_NUMBER, TIME, DEPOSITE) " +
                        "VALUES ('" + s1 + "','" + s2 + "','" + s3 + "','" + s4 + "','" + s5 + "','" + s6 + "','" + s7 + "','" + s8 + "')";

                // UPDATE ROOM AVAILABILITY
                String q1 = "UPDATE ROOM SET AVAILABILITY = 'Occupied' WHERE ROOM_NO = '" + s6 + "'";

                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);

                JOptionPane.showMessageDialog(null, "Patient Added Successfully!");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }


}

