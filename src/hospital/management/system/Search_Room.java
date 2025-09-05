package hospital.management.system;

import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Search_Room extends JFrame {

    Search_Room() {
        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 690, 490);
        panel.setBackground(new Color(90, 156, 163));
        panel.setLayout(null);
        add(panel);

        JLabel FOR = new JLabel("SEARCH FOR ROOM");
        FOR.setBounds(250, 11, 250, 31);
        FOR.setFont(new Font("Tahoma", Font.BOLD, 18));
        FOR.setForeground(Color.WHITE);
        panel.add(FOR);

        JLabel STATUS = new JLabel("STATUS");
        STATUS.setBounds(70, 70, 80, 20);
        STATUS.setFont(new Font("Tahoma", Font.BOLD, 14));
        STATUS.setForeground(Color.WHITE);
        panel.add(STATUS);

        // ✅ Changed Choice → JComboBox
        String[] statusOptions = {"AVAILABLE", "OCCUPIED"};
        JComboBox<String> choice = new JComboBox<>(statusOptions);
        choice.setBounds(170, 70, 150, 25);
        panel.add(choice);

        JTable table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0, 187, 700, 210);
        panel.add(scrollPane);

        try {
            conn c = new conn();
            String Q = "SELECT * FROM ROOM";
            ResultSet resultSet = c.statement.executeQuery(Q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel ROOMNO = new JLabel("ROOM NUMBER");
        ROOMNO.setBounds(23, 162, 150, 20);
        ROOMNO.setFont(new Font("Tahoma", Font.BOLD, 14));
        ROOMNO.setForeground(Color.WHITE);
        panel.add(ROOMNO);

        JLabel AVAILABLE = new JLabel("AVAILABILITY");
        AVAILABLE.setBounds(175, 162, 150, 20);
        AVAILABLE.setFont(new Font("Tahoma", Font.BOLD, 14));
        AVAILABLE.setForeground(Color.WHITE);
        panel.add(AVAILABLE);

        JLabel PRICE = new JLabel("PRICE");
        PRICE.setBounds(400, 162, 150, 20);
        PRICE.setFont(new Font("Tahoma", Font.BOLD, 14));
        PRICE.setForeground(Color.WHITE);
        panel.add(PRICE);

        JLabel BED = new JLabel("BED TYPE");
        BED.setBounds(580, 162, 150, 20);
        BED.setFont(new Font("Tahoma", Font.BOLD, 14));
        BED.setForeground(Color.WHITE);
        panel.add(BED);

        JButton b1 = new JButton("SEARCH");
        b1.setBounds(200, 420, 120, 30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        panel.add(b1);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedStatus = choice.getSelectedItem().toString();
                String q = "SELECT * FROM ROOM WHERE AVAILABILITY = '" + selectedStatus + "'";

                try {
                    conn c = new conn();
                    ResultSet resultSet = c.statement.executeQuery(q);
                    table.setModel(DbUtils.resultSetToTableModel(resultSet));
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton BACK = new JButton("BACK");
        BACK.setBounds(350, 420, 100, 30);
        BACK.setBackground(Color.WHITE);
        panel.add(BACK);
        BACK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(700, 500);
        setLayout(null);
        setLocation(450, 250);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Search_Room();
    }
}
