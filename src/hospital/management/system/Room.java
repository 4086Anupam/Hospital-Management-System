package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {

    JTable table;

    Room(){

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 890, 590);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);


        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/roomm.png"));
        Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(600, 200, 200, 200);
        panel.add(label);

       table = new JTable();
       table.setBounds(10,40,500,400);
       table.setBackground(new Color(90,156,163));
       panel.add(table);

          try {

              conn c =new conn();
              String query = "select * from ROOM";
              ResultSet resultSet = c.statement.executeQuery(query);
              table.setModel(DbUtils.resultSetToTableModel(resultSet));

          }catch (Exception e){
             e.printStackTrace();
          }

        JLabel label1 = new JLabel("ROOM NO");
        label1.setBounds(12, 15, 80, 15);
        label1.setFont(new Font("Tahoma", Font.BOLD, 13));
        panel.add(label1);

        JLabel label2 = new JLabel("AVAILABILITY");
        label2.setBounds(110, 15, 120, 15);
        label2.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label2);

        JLabel label3 = new JLabel("PRICE");
        label3.setBounds(250, 15, 120, 15);
        label3.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label3);


        JLabel label4 = new JLabel("BED TYPE");
        label4.setBounds(375, 15, 120, 15);
        label4.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(label4);

        JButton b1 = new JButton("BACK");
        b1.setBounds(200,500,120,30);
        b1.setBackground(Color.white);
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
        setLocation(300, 230);
        setVisible(true);
    }


    public static void main(String[] args) {
        new Room();


    }



}
