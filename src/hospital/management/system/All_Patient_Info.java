package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class All_Patient_Info extends JFrame {
  JTable table;


    All_Patient_Info(){
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);



        table = new JTable();
        table.setBounds(10,40,900,450);
        table.setBackground(new Color(90,156,163));
        table.setFont(new Font("Tahoma",Font.BOLD,10));
        panel.add(table);


        try{
        conn c = new conn();
        String Quary = "select * from PATIENT_INFO";
            ResultSet resultSet = c.statement.executeQuery(Quary);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e){
            e.printStackTrace();
        }


        JLabel label1 = new JLabel("ID");
        label1.setBounds(30, 11, 100, 20);
        label1.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label1);

        JLabel label2 = new JLabel("NUMBER");
        label2.setBounds(150, 11, 50, 20);
        label2.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label2);

        JLabel label3 = new JLabel("NAME");
        label3.setBounds(300, 11, 50, 20);
        label3.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label3);

        JLabel label4 = new JLabel("GENDER");
        label4.setBounds(400, 11, 120, 20);
        label4.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label4);


        JLabel label5 = new JLabel("DISEASE");
        label5.setBounds(500, 11, 50, 20);
        label5.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label5);

        JLabel label6 = new JLabel("ROOM NO");
        label6.setBounds(600, 11, 100, 20);
        label6.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label6);

        JLabel label7 = new JLabel("TIME");
        label7.setBounds(700, 11, 50, 20);
        label7.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label7);

        JLabel label8 = new JLabel("DEPOSITE");
        label8.setBounds(800, 11, 120, 20);
        label8.setFont(new Font("Tahoma", Font.BOLD, 11));
        panel.add(label8);


        JButton b1 = new JButton("BACK");
        b1.setBounds(400,510,100,40);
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
        setSize(900, 600);
        setLayout(null);
        setLocation(300, 200);
        setVisible(true);

    }


    public static void main(String[] args) {
        new All_Patient_Info();


    }

}
