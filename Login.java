import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;


public class Login extends JFrame  implements ActionListener{

    JButton b1,b2,b3;

    JTextField t21;

    JPasswordField t31;

   Login() {
        setTitle("ATM");  

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atmlogo.jpg"));
        Image i12=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i13=new ImageIcon(i12);
        JLabel l1=new JLabel(i13);
        l1.setBounds(70, 10, 100, 100);
        add(l1);

        JLabel t1=new JLabel("WELCOME TO ATM");
        t1.setFont(new Font("Comic Sans MS",Font.BOLD,38));
        t1.setBounds(200, 40, 400, 40);
        add(t1);

        JLabel t2=new JLabel("Enter Card No. : ");
        t2.setFont(new Font("Comic Sans MS",Font.BOLD,20));
        t2.setBounds(120, 150, 200, 40);
        add(t2);

        t21=new JTextField();
        t21.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t21.setBounds(350, 150, 250, 40);
        add(t21);

        JLabel t3=new JLabel("Enter PIN : ");
        t3.setFont(new Font("Comic Sans MS",Font.BOLD,20));
        t3.setBounds(120, 220, 250, 40);
        add(t3);

        t31=new JPasswordField();
        t31.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31.setBounds(350, 220, 250, 40);
        add(t31);

        b1=new JButton("SIGN IN");
        b1.setBounds(250, 300, 100, 30);
        b1.setBackground(Color.GRAY);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);

        b2=new JButton("CLEAR");
        b2.setBounds(380, 300, 100, 30);
        b2.setBackground(Color.GRAY);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        add(b2);

        b3=new JButton("SIGN UP");
        b3.setBounds(250, 350, 230, 30);
        b3.setBackground(Color.GRAY);
        b3.setForeground(Color.WHITE);
        b3.addActionListener(this);
        add(b3);

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(800, 480);
        setVisible(true);
        setLocation(350,200);

   }

   public void actionPerformed(ActionEvent ae){
     if(ae.getSource()==b2){
          t21.setText("");
          t31.setText("");
     }
     else if(ae.getSource()==b1){
          Conn c=new Conn();
          String cardno=t21.getText();
          String pinno=t31.getText();
          String querry= "SELECT * FROM login WHERE card_no = '"+cardno+"' AND pin_no = '"+pinno+"'";
          try {
              ResultSet r = c.s.executeQuery(querry);
              if(r.next()){
               setVisible(false);
               new Signin(pinno).setVisible(true);
              }
              else{
               JOptionPane.showMessageDialog(null, "wrong card or pin no.");
              }
          } catch (Exception e) {
               JOptionPane.showMessageDialog(null, "something went wrong!");
               System.out.println(e);
          }
     }
     else if(ae.getSource()==b3){
          setVisible(false);
          new Signup().setVisible(true);
     }
   }

   public static void main(String args[]) {
      new Login();
   }
}
