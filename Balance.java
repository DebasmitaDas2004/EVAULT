import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Balance extends JFrame implements ActionListener{

    String pinno;
    JButton b2back;
    JLabel l1;
    int bal=0;

    public Balance(String pinno) {
        this.pinno=pinno;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atminterface.png"));
        Image i12=i1.getImage().getScaledInstance(700, 500, Image.SCALE_DEFAULT);
        ImageIcon i13=new ImageIcon(i12);
        l1=new JLabel(i13);
        l1.setBounds(0, 50, 700, 600);
        add(l1);

        JLabel t1=new JLabel("Your latest Bank balance is :");
        t1.setFont(new Font("Comic Sans MS",Font.BOLD,16));
        t1.setBackground(Color.BLACK);
        t1.setForeground(Color.WHITE);
        t1.setBounds(110, 150, 400, 40);
        l1.add(t1);

        b2back=new JButton("back");
        b2back.setBounds(270, 320, 130, 30);
        b2back.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b2back.setForeground(Color.BLACK);
        b2back.addActionListener(this);
        l1.add(b2back);

        try {

            Conn c= new Conn();
            ResultSet r=c.s.executeQuery("SELECT * FROM bank WHERE pin_no = '"+pinno+"'");
            
            while(r.next()){
                if(r.getString("type").equals("Deposite")){
                    bal=bal + Integer.parseInt(r.getString("ammount"));
                }
                else{
                    bal=bal - Integer.parseInt(r.getString("ammount"));
                }
            }

        } catch (Exception e) {
            System.out.println(e);
            JOptionPane.showMessageDialog(null, "Something went wrong!");
        }

        JLabel finalbal=new JLabel("Rs. "+bal);
        finalbal.setFont(new Font("Comic Sans MS",Font.BOLD,16));
        finalbal.setBackground(Color.BLACK);
        finalbal.setForeground(Color.WHITE);
        finalbal.setBounds(200, 190, 300, 40);
        l1.add(finalbal);

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(700, 700);
        setVisible(true);
        setLocation(400,50);
    }

    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource()==b2back){
            setVisible(false);
            new Signin(pinno).setVisible(true);
        }

    }

    public static void main(String[] args) {
        new Balance("");
    }
}
