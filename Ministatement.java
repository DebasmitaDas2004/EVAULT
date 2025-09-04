import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Ministatement extends JFrame implements ActionListener{

    String pinno;
    JButton b2back;

    Ministatement(String pinno){
        this.pinno=pinno;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atmlogo.jpg"));
        Image i12=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i13=new ImageIcon(i12);
        JLabel l1=new JLabel(i13);
        l1.setBounds(70, 10, 100, 100);
        add(l1);

        JLabel t1=new JLabel("Mini Statement");
        t1.setFont(new Font("Comic Sans MS",Font.BOLD,18));
        t1.setBounds(200, 40, 400, 40);
        add(t1);

        JLabel card=new JLabel("Your Card no. is : ");
        card.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        card.setBounds(80, 120, 500, 30);
        add(card);

        try{
            Conn c= new Conn();
            ResultSet r=c.s.executeQuery("SELECT * FROM login WHERE pin_no = '"+pinno+"'");
            while(r.next()){
                card.setText("Your Card no. is : "+r.getString("card_no").substring(0,4)+"-XXXX-XXXX-"+r.getString("card_no").substring(12,16));
            }
        } catch(Exception e){
            System.out.println(e);
            JOptionPane.showMessageDialog(null, "Something went wrong!");
        }

        JLabel mini=new JLabel("");
        mini.setFont(new Font("Comic Sans MS",Font.BOLD,16));
        mini.setBounds(80, 170, 500, 330);
        add(mini);

        try{
            Conn c= new Conn();
            ResultSet r=c.s.executeQuery("SELECT * FROM bank WHERE pin_no = '"+pinno+"'");
            while(r.next()){
                mini.setText(mini.getText()+"<html>"+r.getString("date")+" | "+r.getString("type")+" | "+r.getString("ammount")+"<br>"+"<br>"+"<html>");
            }
        } catch(Exception e){
            System.out.println(e);
            JOptionPane.showMessageDialog(null, "Something went wrong!");
        }

        JLabel bala=new JLabel("Your latest bank balance is : ");
        bala.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        bala.setBounds(80, 520, 500, 30);
        add(bala);

        try{
            int bal=0;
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
            bala.setText("Your latest bank balance is : Rs. "+bal);
        } catch(Exception e){
            System.out.println(e);
            JOptionPane.showMessageDialog(null, "Something went wrong!");
        }

        b2back=new JButton("back");
        b2back.setBounds(500, 600, 100, 30);
        b2back.setFont(new Font("Comic Sans MS",Font.BOLD,16));
        b2back.setForeground(Color.BLACK);
        b2back.addActionListener(this);
        add(b2back);

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(700, 700);
        setVisible(true);
        setLocation(400,50);
    }

    public void actionPerformed(ActionEvent ae){
        try {
            if(ae.getSource()==b2back){
                setVisible(false);
                new Signin(pinno).setVisible(true);
            }
        } catch (Exception e) {
            System.out.println(e);
            JOptionPane.showMessageDialog(null, "Something went wrong!");
        }
    }

    public static void main(String[] args) {
        new Ministatement("");
    }
}
