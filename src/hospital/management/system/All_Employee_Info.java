package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class All_Employee_Info extends JFrame {
      JTable table;
    All_Employee_Info(){

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 690, 490);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        table = new JTable();
        table.setBounds(10,40,700,350);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma",Font.BOLD,10));
        panel.add(table);

     try {

         conn c = new conn();
         String Queray = "select * from All_Employee_Info";
         ResultSet resultSet = c.statement.executeQuery(Queray);
         table.setModel(DbUtils.resultSetToTableModel(resultSet));
     }catch (Exception E){
         E.printStackTrace();
     }



        JLabel label1 = new JLabel("EMP_ID");
        label1.setBounds(30, 11, 50, 20);
        label1.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label1);

        JLabel label2 = new JLabel("NAME");
        label2.setBounds(120, 11, 50, 20);
        label2.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label2);

        JLabel label3 = new JLabel("AGE");
        label3.setBounds(230, 11, 50, 20);
        label3.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label3);

        JLabel label4 = new JLabel("PHONE NUMBER");
        label4.setBounds(310, 11, 120, 20);
        label4.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label4);

        JLabel label5 = new JLabel("SALARY");
        label5.setBounds(430, 11, 50, 20);
        label5.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label5);

        JLabel label6 = new JLabel("GMAIL");
        label6.setBounds(530, 11, 50, 20);
        label6.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label6);

        JLabel label7 = new JLabel("AADHAR_ID");
        label7.setBounds(615, 11, 100, 20);
        label7.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label7);




        JButton b1 = new JButton("BACK");
        b1.setBounds(300,390,100,30);
        b1.setBackground(Color.white);
        b1.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(b1);
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(700, 500);
        setLayout(null);
        setLocation(350, 250);
        setVisible(true);

    }

    public static void main (String [] args){
        new All_Employee_Info();

    }



}
