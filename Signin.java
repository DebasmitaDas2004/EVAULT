import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Signin extends JFrame implements ActionListener{

    JButton b1deposite,b2cashwithdrawl,b3fastcash,b4ministatement,b5pinchange,b6balanceenquiry,b7exit;
    String pinno;

    Signin(String pinno){
        this.pinno=pinno;
        setTitle("TRANSACTION PAGE");

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atminterface.png"));
        Image i12=i1.getImage().getScaledInstance(700, 500, Image.SCALE_DEFAULT);
        ImageIcon i13=new ImageIcon(i12);
        JLabel l1=new JLabel(i13);
        l1.setBounds(0, 50, 700, 600);
        add(l1);

        JLabel t1=new JLabel("Please select your transaction :");
        t1.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t1.setBackground(Color.BLACK);
        t1.setForeground(Color.WHITE);
        t1.setBounds(110, 120, 400, 40);
        l1.add(t1);

        b1deposite=new JButton("deposite");
        b1deposite.setBounds(120, 230, 130, 30);
        b1deposite.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b1deposite.setForeground(Color.BLACK);
        b1deposite.addActionListener(this);
        l1.add(b1deposite);

        b2cashwithdrawl=new JButton("cash withdrawl");
        b2cashwithdrawl.setBounds(270, 230, 130, 30);
        b2cashwithdrawl.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b2cashwithdrawl.setForeground(Color.BLACK);
        b2cashwithdrawl.addActionListener(this);
        l1.add(b2cashwithdrawl);

        b3fastcash=new JButton("fast cash");
        b3fastcash.setBounds(120, 270, 130, 30);
        b3fastcash.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b3fastcash.setForeground(Color.BLACK);
        b3fastcash.addActionListener(this);
        l1.add(b3fastcash);

        b4ministatement=new JButton("mini statement");
        b4ministatement.setBounds(270, 270, 130, 30);
        b4ministatement.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b4ministatement.setForeground(Color.BLACK);
        b4ministatement.addActionListener(this);
        l1.add(b4ministatement);

        b5pinchange=new JButton("pin change");
        b5pinchange.setBounds(120, 310, 130, 30);
        b5pinchange.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b5pinchange.setForeground(Color.BLACK);
        b5pinchange.addActionListener(this);
        l1.add(b5pinchange);

        b6balanceenquiry=new JButton("balance enquiry");
        b6balanceenquiry.setBounds(270, 310, 130, 30);
        b6balanceenquiry.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b6balanceenquiry.setForeground(Color.BLACK);
        b6balanceenquiry.addActionListener(this);
        l1.add(b6balanceenquiry);

        b7exit=new JButton("exit");
        b7exit.setBounds(270, 350, 130, 30);
        b7exit.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b7exit.setForeground(Color.BLACK);
        b7exit.addActionListener(this);
        l1.add(b7exit);

        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setSize(700, 700);
        setVisible(true);
        setLocation(400,50);
    }

    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource()== b7exit){
            setVisible(false);
            new Login().setVisible(true);
        }
        else if(ae.getSource()==b1deposite){
            setVisible(false);
            new Deposite(pinno).setVisible(true);
        }
        else if (ae.getSource()==b2cashwithdrawl){
            setVisible(false);
            new Withdrawl(pinno).setVisible(true);
        }
        else if(ae.getSource()==b3fastcash){
            setVisible(false);
            new Fastcash(pinno).setVisible(true);
        }
        else if(ae.getSource()==b6balanceenquiry){
            setVisible(false);
            new Balance(pinno).setVisible(true);
        }
        else if(ae.getSource()==b4ministatement){
            setVisible(false);
            new Ministatement(pinno).setVisible(true);
        }
        else if(ae.getSource()==b5pinchange){
            setVisible(false);
            new Pinchange(pinno).setVisible(true);
        }
        try {
            
        } 
        catch (Exception e) 
        {
            System.out.println(e);
            JOptionPane.showMessageDialog(null, "something went wrong!");
        }
   }

    public static void main(String[] args) {
        new Signin("");
    }
}
