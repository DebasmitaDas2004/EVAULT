import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class Fastcash extends JFrame implements ActionListener{

    JButton b100,b500,b1000,b2000,b5000,b10000,bback;
    String pinno;

    Fastcash(String pinno){

        this.pinno=pinno;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atminterface.png"));
        Image i12=i1.getImage().getScaledInstance(700, 500, Image.SCALE_DEFAULT);
        ImageIcon i13=new ImageIcon(i12);
        JLabel l1=new JLabel(i13);
        l1.setBounds(0, 50, 700, 600);
        add(l1);

        JLabel t1=new JLabel("Select withdrawl ammount :");
        t1.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t1.setBackground(Color.BLACK);
        t1.setForeground(Color.WHITE);
        t1.setBounds(110, 120, 400, 40);
        l1.add(t1);

        b100=new JButton("Rs.100");
        b100.setBounds(120, 230, 130, 30);
        b100.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b100.setForeground(Color.BLACK);
        b100.addActionListener(this);
        l1.add(b100);

        b500=new JButton("Rs.500");
        b500.setBounds(270, 230, 130, 30);
        b500.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b500.setForeground(Color.BLACK);
        b500.addActionListener(this);
        l1.add(b500);

        b1000=new JButton("Rs.1000");
        b1000.setBounds(120, 270, 130, 30);
        b1000.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b1000.setForeground(Color.BLACK);
        b1000.addActionListener(this);
        l1.add(b1000);

        b2000=new JButton("Rs.2000");
        b2000.setBounds(270, 270, 130, 30);
        b2000.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b2000.setForeground(Color.BLACK);
        b2000.addActionListener(this);
        l1.add(b2000);

        b5000=new JButton("Rs.5000");
        b5000.setBounds(120, 310, 130, 30);
        b5000.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b5000.setForeground(Color.BLACK);
        b5000.addActionListener(this);
        l1.add(b5000);

        b10000=new JButton("Rs.10000");
        b10000.setBounds(270, 310, 130, 30);
        b10000.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b10000.setForeground(Color.BLACK);
        b10000.addActionListener(this);
        l1.add(b10000);

        bback=new JButton("back");
        bback.setBounds(270, 350, 130, 30);
        bback.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        bback.setForeground(Color.BLACK);
        bback.addActionListener(this);
        l1.add(bback);

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(700, 700);
        setVisible(true);
        setLocation(400,50);
    }

    public void actionPerformed(ActionEvent ae){
        
        String with=null;

        if(ae.getSource()==b100){
            with="100";
            Date date=new Date();

            try{
                Conn c=new Conn();
                String querry="INSERT INTO bank VALUES('"+pinno+"','"+date+"','Withdrawl','"+with+"')";
                c.s.executeUpdate(querry);
                JOptionPane.showMessageDialog(null, "Rs. "+with+" is \nsuccessfully withdrew from your account !");
                setVisible(false);
                new Signin(pinno).setVisible(true);
            }
            catch(Exception e){
                System.out.println(e);
                JOptionPane.showMessageDialog(null, "something went wrong!");
            }
        }
        else if(ae.getSource()==b500){
            with="500";
            Date date=new Date();

            try{
                Conn c=new Conn();
                String querry="INSERT INTO bank VALUES('"+pinno+"','"+date+"','Withdrawl','"+with+"')";
                c.s.executeUpdate(querry);
                JOptionPane.showMessageDialog(null, "Rs. "+with+" is \nsuccessfully withdrew from your account !");
                setVisible(false);
                new Signin(pinno).setVisible(true);
            }
            catch(Exception e){
                System.out.println(e);
                JOptionPane.showMessageDialog(null, "something went wrong!");
            }
        }
        else if(ae.getSource()==b1000){
            with="1000";
            Date date=new Date();

            try{
                Conn c=new Conn();
                String querry="INSERT INTO bank VALUES('"+pinno+"','"+date+"','Withdrawl','"+with+"')";
                c.s.executeUpdate(querry);
                JOptionPane.showMessageDialog(null, "Rs. "+with+" is \nsuccessfully withdrew from your account !");
                setVisible(false);
                new Signin(pinno).setVisible(true);
            }
            catch(Exception e){
                System.out.println(e);
                JOptionPane.showMessageDialog(null, "something went wrong!");
            }
        }
        else if(ae.getSource()==b2000){
            with="2000";
            Date date=new Date();

            try{
                Conn c=new Conn();
                String querry="INSERT INTO bank VALUES('"+pinno+"','"+date+"','Withdrawl','"+with+"')";
                c.s.executeUpdate(querry);
                JOptionPane.showMessageDialog(null, "Rs. "+with+" is \nsuccessfully withdrew from your account !");
                setVisible(false);
                new Signin(pinno).setVisible(true);
            }
            catch(Exception e){
                System.out.println(e);
                JOptionPane.showMessageDialog(null, "something went wrong!");
            }
        }
        else if(ae.getSource()==b5000){
            with="5000";
            Date date=new Date();

            try{
                Conn c=new Conn();
                String querry="INSERT INTO bank VALUES('"+pinno+"','"+date+"','Withdrawl','"+with+"')";
                c.s.executeUpdate(querry);
                JOptionPane.showMessageDialog(null, "Rs. "+with+" is \nsuccessfully withdrew from your account !");
                setVisible(false);
                new Signin(pinno).setVisible(true);
            }
            catch(Exception e){
                System.out.println(e);
                JOptionPane.showMessageDialog(null, "something went wrong!");
            }
        }
        else if(ae.getSource()==b10000){
            with="10000";
            Date date=new Date();

            try{
                Conn c=new Conn();
                String querry="INSERT INTO bank VALUES('"+pinno+"','"+date+"','Withdrawl','"+with+"')";
                c.s.executeUpdate(querry);
                JOptionPane.showMessageDialog(null, "Rs. "+with+" is \nsuccessfully withdrew from your account !");
                setVisible(false);
                new Signin(pinno).setVisible(true);
            }
            catch(Exception e){
                System.out.println(e);
                JOptionPane.showMessageDialog(null, "something went wrong!");
            }
        }
        else if(ae.getSource()==bback){
            setVisible(false);
            new Signin(pinno).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Fastcash("");
    }
}
