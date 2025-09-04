import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class Deposite extends JFrame implements ActionListener{

    JTextField t1depammount;
    JButton b1deposite,b2back;
    String pinno;

    Deposite(String pinno){

        this.pinno=pinno;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atminterface.png"));
        Image i12=i1.getImage().getScaledInstance(700, 500, Image.SCALE_DEFAULT);
        ImageIcon i13=new ImageIcon(i12);
        JLabel l1=new JLabel(i13);
        l1.setBounds(0, 50, 700, 600);
        add(l1);

        JLabel t1=new JLabel("Enter the ammount you want to deposite :");
        t1.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t1.setBackground(Color.BLACK);
        t1.setForeground(Color.WHITE);
        t1.setBounds(110, 120, 400, 40);
        l1.add(t1);

        t1depammount=new JTextField();
        t1depammount.setFont(new Font("Comic Sans MS",Font.BOLD,20));
        t1depammount.setBackground(Color.WHITE);
        t1depammount.setForeground(Color.BLACK);
        t1depammount.setBounds(150, 200, 200, 50);
        l1.add(t1depammount);

        b1deposite=new JButton("deposite");
        b1deposite.setBounds(270, 320, 130, 30);
        b1deposite.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b1deposite.setForeground(Color.BLACK);
        b1deposite.addActionListener(this);
        l1.add(b1deposite);

        b2back=new JButton("back");
        b2back.setBounds(120, 320, 130, 30);
        b2back.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b2back.setForeground(Color.BLACK);
        b2back.addActionListener(this);
        l1.add(b2back);

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(700, 700);
        setVisible(true);
        setLocation(400,50);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==b1deposite){
            String dept=t1depammount.getText();
            Date date=new Date();

            if(dept.equals("")){
                JOptionPane.showMessageDialog(null, "You have not entered the ammount !");
            }
            else{
                try{
                    Conn c=new Conn();
                    String querry="INSERT INTO bank VALUES('"+pinno+"','"+date+"','Deposite','"+dept+"')";
                    c.s.executeUpdate(querry);
                    JOptionPane.showMessageDialog(null, "Rs. "+dept+" is \nsuccessfully deposited to your account !");
                    setVisible(false);
                    new Signin(pinno).setVisible(true);
                }
                catch(Exception e){
                    System.out.println(e);
                    JOptionPane.showMessageDialog(null, "something went wrong!");
                }
            }
        }
        else if(ae.getSource()==b2back){
            setVisible(false);
            new Signin(pinno).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Deposite("");
    }
}
