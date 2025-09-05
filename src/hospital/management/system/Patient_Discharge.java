package hospital.management.system;

import javax.swing.*;
import javax.xml.crypto.Data;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class Patient_Discharge extends JFrame {

      Patient_Discharge(){



          JPanel panel = new JPanel();
          panel.setBounds(10, 10, 790, 390);
          panel.setBackground(new Color(90, 156, 163));
          panel.setLayout(null);
          add(panel);




          JLabel label1 = new JLabel("CHECK-OUT");
          label1.setBounds(50, -70, 150, 200);
          label1.setFont(new Font("Tahoma", Font.BOLD, 20));
          label1.setForeground(Color.WHITE);
          panel.add(label1);

          JLabel label2 = new JLabel("CUSTOMER_ID");
          label2.setBounds(30, -10, 150, 200);
          label2.setFont(new Font("Tahoma", Font.BOLD, 14));
          label2.setForeground(Color.WHITE);
          panel.add(label2);

            Choice choice= new Choice();
            choice.setBounds(200, 80, 150, 20);
            panel.add(choice);

            try{
                 conn c = new conn();
                ResultSet resultSet = c.statement.executeQuery("select * from PATIENT_INFO");
                  while (resultSet.next()){
                      choice.add(resultSet.getString("NUMBER"));
                  }
            }catch(Exception e){
                e.printStackTrace();
            }

          JLabel label3 = new JLabel("ROOM NUMBER");
          label3.setBounds(30, 130, 150, 20);
          label3.setFont(new Font("Tahoma", Font.BOLD, 14));
          label3.setForeground(Color.WHITE);
          panel.add(label3);

          JLabel RN = new JLabel();
          RN.setBounds(200, 130, 150, 20);
          RN.setFont(new Font("Tahoma", Font.BOLD, 14));
         RN.setForeground(Color.WHITE);
          panel.add(RN);

          JLabel label4 = new JLabel("IN TIME");
          label4.setBounds(30, 180, 150, 20);
          label4.setFont(new Font("Tahoma", Font.BOLD, 14));
          label4.setForeground(Color.WHITE);
          panel.add(label4);


          JLabel INTIME = new JLabel();
          INTIME.setBounds(200, 180, 250, 20);
          INTIME.setFont(new Font("Tahoma", Font.BOLD, 14));
          INTIME.setForeground(Color.WHITE);
          panel.add(INTIME);

          JLabel label5 = new JLabel("OUT TIME");
          label5.setBounds(30, 230, 150, 20);
          label5.setFont(new Font("Tahoma", Font.BOLD, 14));
          label5.setForeground(Color.WHITE);
          panel.add(label5);


          Date date = new Date();

          JLabel OUTTIME = new JLabel(""+date);
          OUTTIME.setBounds(200, 230, 250, 20);
          OUTTIME.setFont(new Font("Tahoma", Font.BOLD, 14));
          OUTTIME.setForeground(Color.WHITE);
          panel.add(OUTTIME);

          JButton jButton = new JButton("DISCHARGE");
          jButton.setBounds(30,300,120,30);
           jButton.setForeground(Color.WHITE);
           jButton.setBackground(Color.BLACK);
           panel.add(jButton);
           jButton.addActionListener(new ActionListener() {
               @Override
               public void actionPerformed(ActionEvent e) {
                   conn c = new conn();
                   try {
                       c.statement.executeUpdate("DELETE from PATIENT_INFO where NUMBER ='" + choice.getSelectedItem() + "'");
                       c.statement.executeUpdate("update ROOM set AVAILABILITY = 'AVAILABILITY' where ROOM_NO='" + RN.getText() + "'");
                       JOptionPane.showMessageDialog(null,"Done");
                       setVisible(false);
                   }catch (Exception d){
                       d.printStackTrace();
                   }
               }
           });

          JButton B2 = new JButton("CHECK");
          B2.setBounds(175,300,120,30);
          B2 .setForeground(Color.WHITE);
          B2 .setBackground(Color.BLACK);
          panel.add(B2 );

          B2.addActionListener(new ActionListener() {
              @Override
              public void actionPerformed(ActionEvent e) {
                  conn c = new conn();

                  try{

                  ResultSet resultSet = c.statement.executeQuery("select * from PATIENT_INFO where NUMBER='"+choice.getSelectedItem()+"'");
                  while (resultSet.next()){
                      RN.setText(resultSet.getString("ROOM_NUMBER"));
                      INTIME.setText(resultSet.getString("TIME"));
                  }

                  }catch (Exception E){
                      E.printStackTrace();
                  }
              }
          });



          JButton B3 = new JButton("BACK");
          B3.setBounds(320,300,120,30);
          B3 .setForeground(Color.WHITE);
          B3 .setBackground(Color.BLACK);
          panel.add(B3);
          B3.addActionListener(new ActionListener() {
              @Override
              public void actionPerformed(ActionEvent e) {
                  setVisible(false);
              }
          });






          setUndecorated(true);
          setSize(800, 400);
          setLayout(null);
          setLocation(400, 250);
          setVisible(true);
      }
    public static void main(String[] args) {

        new Patient_Discharge();

    }


}
