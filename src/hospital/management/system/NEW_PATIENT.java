package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;



public class NEW_PATIENT extends JFrame implements ActionListener {
    JComboBox combobox;
    JTextField textFieldNumber,textName, textFieldDisease, textFieldDeposite;
    JRadioButton r1,r2;
    Choice c1;

    JLabel date;
    JButton b1,b2;
    NEW_PATIENT(){
        JPanel panel = new JPanel();
        panel.setBounds(6,6,840,540);
        panel.setBackground(new Color(90,156,163));
        panel.setLayout(null);
        add(panel);

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/download.jpeg"));
 Image image = imageIcon.getImage().getScaledInstance(200,200,Image.SCALE_DEFAULT);
 ImageIcon imageIcon1 = new ImageIcon(image);
 JLabel label = new JLabel(imageIcon1);
 label.setBounds(550,100,200,200);
 panel.add(label);

 JLabel labelName= new JLabel("NEW PATIENT FORM");
 labelName.setBounds(118,11,260,53);
 labelName.setFont(new Font("Tahoma",Font.BOLD,20));
 panel.add(labelName);

        JLabel labelID= new JLabel("ID:");
        labelID.setBounds(35,76,200,14);
        labelID.setFont(new Font("Tahoma",Font.BOLD,14));
        labelID.setForeground(Color.white);
        panel.add(labelID);


        combobox= new JComboBox(new String[]{"Aadhar card","Driving licence","Passport","Pan card"});
        combobox.setBounds(271,73,150,20);
        combobox.setBackground(new Color(3,45,48));
        combobox.setForeground(Color.white);
        combobox.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(combobox);

        JLabel labelNumber= new JLabel("ID-Number:");
        labelNumber.setBounds(35,111,200,14);
        labelNumber.setFont(new Font("Tahoma",Font.BOLD,14));
        labelNumber.setForeground(Color.white);
        panel.add(labelNumber);

        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(271,111,150,20);
        panel.add(textFieldNumber);

        JLabel labelName1= new JLabel("Name:");
        labelName1.setBounds(35,151,200,14);
        labelName1.setFont(new Font("Tahoma",Font.BOLD,14));
        labelName1.setForeground(Color.white);
        panel.add(labelName1);

        textName = new JTextField();
        textName.setBounds(271,151,150,20);
        panel.add(textName);

        JLabel labelGender= new JLabel("Gender:");
        labelGender.setBounds(35,191,200,14);
        labelGender.setFont(new Font("Tahoma",Font.BOLD,14));
        labelGender.setForeground(Color.white);
        panel.add(labelGender);


        r1 = new JRadioButton("Male");
        r1.setFont(new Font("tahoma",Font.BOLD,14));
        r1.setForeground(Color.black);
        r1.setBounds(271,191,80,15);
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("tahoma",Font.BOLD,14));
        r2.setForeground(Color.black);
        r2.setBounds(350,191,80,15);
        panel.add(r2);


        JLabel labelDiesease= new JLabel("Diesease:");
        labelDiesease.setBounds(35,231,200,14);
        labelDiesease.setFont(new Font("Tahoma",Font.BOLD,14));
        labelDiesease.setForeground(Color.white);
        panel.add(labelDiesease);

        textFieldDisease = new JTextField();
        textFieldDisease.setBounds(271,231,150,20);
        panel.add(textFieldDisease);


        JLabel labelRoom= new JLabel("Room:");
        labelRoom.setBounds(35,274,200,14);
        labelRoom.setFont(new Font("Tahoma",Font.BOLD,14));
        labelRoom.setForeground(Color.white);
        panel.add(labelRoom);
//Room choice//
c1= new Choice();
try{
    connection c= new connection();
    ResultSet resultSet = c.statement.executeQuery("select * from Room");
    while(resultSet.next()){
        c1.add(resultSet.getString("room_no"));
    }
} catch (Exception e) {
    e.printStackTrace();
}
c1.setBounds(271,274,150,20);
c1.setFont(new Font("Tahoma",Font.BOLD,14));
c1.setForeground(Color.white);
c1.setBackground(new Color(3,45,48));
panel.add(c1);

        JLabel labelDate= new JLabel("Time:");
        labelDate.setBounds(35,316,200,14);
        labelDate.setFont(new Font("Tahoma",Font.BOLD,14));
        labelDate.setForeground(Color.white);
        panel.add(labelDate);

        Date date1 = new Date();
        date = new JLabel(""+date1);
        date.setBounds(271,316,250,14);
        date.setForeground(Color.white);
        date.setFont(new Font("tahoma",Font.BOLD,14));
        panel.add(date);

        JLabel labelDeposite= new JLabel("Deposite:");
        labelDeposite.setBounds(35,359,200,17);
        labelDeposite.setFont(new Font("Tahoma",Font.BOLD,14));
        labelDeposite.setForeground(Color.white);
        panel.add(labelDeposite);

        textFieldDeposite = new JTextField();
        textFieldDeposite.setBounds(271,359,150,20);
        panel.add(textFieldDeposite);


  b1=new JButton("Add");
  b1.setBounds(100,430,120,30);
  b1.setForeground(Color.black);
  b1.setBackground(Color.white);
  b1.addActionListener(this);
  panel.add(b1);

        b2=new JButton("Back");
        b2.setBounds(260,430,120,30);
        b2.setForeground(Color.black);
        b1.setBackground(Color.white);
        b2.addActionListener(this);
        panel.add(b2);



setUndecorated(true);
        setSize(850,550);
        setLayout(null);
        setLocation(300,250);
        setVisible(true);
    }
    public static void main(String[] args) {
        new NEW_PATIENT();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            connection c= new connection();
            String radioBTN = null;
            if(r1.isSelected()){
                radioBTN="Male";
            }
            else if(r2.isSelected()){
                radioBTN="Female";
            }
String s1=(String)combobox.getSelectedItem();
            String s2=textFieldNumber.getText();
            String s3=textName.getText();
            String s4=radioBTN;
            String s5 = textFieldDisease.getText();
            String s6=c1.getSelectedItem();
            String s7= date.getText();
            String s8=textFieldDeposite.getText();

            try{
                String q= "insert into Patient_info values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')";
                String q1="update room set Availability='Occupied'where room_no="+s6;
                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);
                JOptionPane.showMessageDialog(null,"Added Successfully");
                setVisible(false);
            } catch (Exception E) {
                E.printStackTrace();
            }

        }else{
            setVisible(false);
        }
    }
}
