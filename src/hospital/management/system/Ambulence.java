package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Ambulence extends JFrame {

Ambulence(){
    JPanel panel = new JPanel();
    panel.setBounds(5, 5, 890, 590);
    panel.setBackground(new Color(90, 156, 163));
    panel.setLayout(null);
    add(panel);



  JTable  table = new JTable();
    table.setBounds(10,40,900,450);
    table.setBackground(new Color(90,156,163));
    table.setFont(new Font("Tahoma",Font.BOLD,10));
    panel.add(table);


    try{
        conn c = new conn();
        String Quary = "select * from AMBULENCE";
        ResultSet resultSet = c.statement.executeQuery(Quary);
        table.setModel(DbUtils.resultSetToTableModel(resultSet));

    }catch (Exception e){
        e.printStackTrace();
    }


    JLabel label1 = new JLabel("NAME");
    label1.setBounds(30, 11, 100, 20);
    label1.setFont(new Font("Tahoma", Font.BOLD, 11));
    panel.add(label1);

    JLabel label2 = new JLabel("GENDER");
    label2.setBounds(200, 11, 50, 20);
    label2.setFont(new Font("Tahoma", Font.BOLD, 11));
    panel.add(label2);

    JLabel label3 = new JLabel("CAR NAME");
    label3.setBounds(375, 11, 100, 20);
    label3.setFont(new Font("Tahoma", Font.BOLD, 11));
    panel.add(label3);

    JLabel label4 = new JLabel("AVAILABLE");
    label4.setBounds(600, 11, 120, 20);
    label4.setFont(new Font("Tahoma", Font.BOLD, 11));
    panel.add(label4);


    JLabel label5 = new JLabel("LOCATION");
    label5.setBounds(750, 11, 100, 20);
    label5.setFont(new Font("Tahoma", Font.BOLD, 11));
    panel.add(label5);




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

        new Ambulence();

    }

}
