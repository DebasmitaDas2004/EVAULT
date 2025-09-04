import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class Withdrawl extends JFrame implements ActionListener{

    JTextField t1withammount;
    JButton b1withdraw,b2back;
    String pinno;

    Withdrawl(String pinno){

        this.pinno=pinno;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atminterface.png"));
        Image i12=i1.getImage().getScaledInstance(700, 500, Image.SCALE_DEFAULT);
        ImageIcon i13=new ImageIcon(i12);
        JLabel l1=new JLabel(i13);
        l1.setBounds(0, 50, 700, 600);
        add(l1);

        JLabel t1=new JLabel("Enter the ammount you want to withdraw :");
        t1.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t1.setBackground(Color.BLACK);
        t1.setForeground(Color.WHITE);
        t1.setBounds(110, 120, 400, 40);
        l1.add(t1);

        t1withammount=new JTextField();
        t1withammount.setFont(new Font("Comic Sans MS",Font.BOLD,20));
        t1withammount.setBackground(Color.WHITE);
        t1withammount.setForeground(Color.BLACK);
        t1withammount.setBounds(150, 200, 200, 50);
        l1.add(t1withammount);

        b1withdraw=new JButton("withdraw");
        b1withdraw.setBounds(270, 320, 130, 30);//
        b1withdraw.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b1withdraw.setForeground(Color.BLACK);
        b1withdraw.addActionListener(this);
        l1.add(b1withdraw);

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
        if(ae.getSource()==b1withdraw){
            String with=t1withammount.getText();
            Date date=new Date();

            if(with.equals("")){
                JOptionPane.showMessageDialog(null, "You have not entered the ammount !");
            }
            else{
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
        }
        else if(ae.getSource()==b2back){
            setVisible(false);
            new Signin(pinno).setVisible(true);
        }
    }

    public static void main(String[] args) {
        new Withdrawl("");
    }
}
