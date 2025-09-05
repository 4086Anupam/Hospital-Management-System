package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {

    Reception(){

        JPanel panel =new JPanel();
        panel.setLayout(null);
        panel.setBounds(5,160,1520,670);
         panel.setBackground(new Color(109,164,170));
          add(panel);


        JPanel panel1 =new JPanel();
        panel1.setLayout(null);
        panel1.setBounds(5,5,1520,150);
        panel1.setBackground(new Color(109,164,170));
        add(panel1);


     ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icon/dr.png"));
     Image image =i1.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
       ImageIcon i2 = new ImageIcon(image);
        JLabel label = new JLabel(i2);
        label.setBounds(1300,0,250,250);
        panel1.add(label);

        ImageIcon i11=new ImageIcon(ClassLoader.getSystemResource("icon/amb.png"));
        Image image1 =i11.getImage().getScaledInstance(300,100,Image.SCALE_DEFAULT);
        ImageIcon i22 = new ImageIcon(image1);
        JLabel label1 = new JLabel(i22);
        label1.setBounds(1000,50,300,100);
        panel1.add(label1);

      JButton b1 = new JButton("ADD NEW PATIENT");
      b1.setBounds(30,15,200,30);
      b1.setBackground(new Color(246,215,118));
      panel1.add(b1);
      b1.addActionListener(new ActionListener() {
          @Override
          public void actionPerformed(ActionEvent e) {
         new New_Patient();  // add patient class
          }
      });

        JButton b2 = new JButton("ROOM");
        b2.setBounds(30,58,200,30);
        b2.setBackground(new Color(246,215,118));
        panel1.add(b2);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
           new Room();
            }
        });

        JButton b3 = new JButton("DEPARTMENT");
        b3.setBounds(30,100,200,30);
        b3.setBackground(new Color(246,215,118));
        panel1.add(b3);
        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new Department();
            }
        });
        JButton b4 = new JButton("EMPLOYEES INFO");
        b4.setBounds(270,15,200,30);
        b4.setBackground(new Color(246,215,118));
        panel1.add(b4);
        b4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new All_Employee_Info();
            }
        });

        JButton b5 = new JButton("PATIENT INFO");
        b5.setBounds(270,58,200,30);
        b5.setBackground(new Color(246,215,118));
        panel1.add(b5);
        b5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
             new All_Patient_Info();
            }
        });

        JButton b6 = new JButton("PATIENT DISCHARGE");
        b6.setBounds(270,100,200,30);
        b6.setBackground(new Color(246,215,118));
        panel1.add(b6);
        b6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
             new Patient_Discharge();
            }
        });

        JButton b7 = new JButton("UPDATE PATIENT DETAILS");
        b7.setBounds(510,15,200,30);
        b7.setBackground(new Color(246,215,118));
        panel1.add(b7);
        b7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
             new Patient_update();
            }
        });


        JButton b8= new JButton("HOSPITAL AMBULANCE");
        b8.setBounds(510,58,200,30);
        b8.setBackground(new Color(246,215,118));
        panel1.add(b8);
        b8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Ambulence();
            }
        });

        JButton b9= new JButton("SEARCH ROOM");
        b9.setBounds(510,100,200,30);
        b9.setBackground(new Color(246,215,118));
        panel1.add(b9);
        b9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                     new Search_Room();
            }
        });

        JButton b10= new JButton("LOGOUT");
        b10.setBounds(750,15,200,30);
        b10.setBackground(new Color(246,215,118));
        panel1.add(b10);
        b10.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                     setVisible(false);
                     new Login();
            }
        });



        setSize(1950,1090);
       getContentPane().setBackground(Color.WHITE);
       setLayout(null);
       setVisible(true);


    }


    public static void main(String[] args) {
        new Reception();
    }
}
