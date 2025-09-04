import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Pinchange extends JFrame implements ActionListener{

    String pinno;
    JPasswordField t21,t31;
    JButton b1change,b2back;

    public Pinchange(String pinno) {
        this.pinno=pinno;

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("atminterface.png"));
        Image i12=i1.getImage().getScaledInstance(700, 500, Image.SCALE_DEFAULT);
        ImageIcon i13=new ImageIcon(i12);
        JLabel l1=new JLabel(i13);
        l1.setBounds(0, 50, 700, 600);
        add(l1);

        JLabel t1=new JLabel("Change your pin :");
        t1.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t1.setBackground(Color.BLACK);
        t1.setForeground(Color.WHITE);
        t1.setBounds(110, 120, 400, 40);
        l1.add(t1);

        JLabel t2=new JLabel("New Pin :");
        t2.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t2.setBackground(Color.BLACK);
        t2.setForeground(Color.WHITE);
        t2.setBounds(150, 180, 200, 30);
        l1.add(t2);

        t21=new JPasswordField();
        t21.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t21.setBackground(Color.WHITE);
        t21.setForeground(Color.BLACK);
        t21.setBounds(280, 180, 100, 30);
        l1.add(t21);

        JLabel t3=new JLabel("Confirm Pin :");
        t3.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t3.setBackground(Color.BLACK);
        t3.setForeground(Color.WHITE);
        t3.setBounds(150, 240, 200, 30);
        l1.add(t3);

        t31=new JPasswordField();
        t31.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31.setBackground(Color.WHITE);
        t31.setForeground(Color.BLACK);
        t31.setBounds(280, 240, 100, 30);
        l1.add(t31);

        b1change=new JButton("change");
        b1change.setBounds(270, 320, 130, 30);
        b1change.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        b1change.setForeground(Color.BLACK);
        b1change.addActionListener(this);
        l1.add(b1change);

        b2back=new JButton("exit");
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
        try{
            String newpin=t21.getText();
            String repin=t31.getText();
            if(ae.getSource()==b1change){
                if(!newpin.equals(repin)){
                    JOptionPane.showMessageDialog(null, "Re-entered pin does not match !");
                    return;
                }
                else{
                    if(newpin.length()!=4){
                        JOptionPane.showMessageDialog(null, "enter a 4 digit valid pin number !");
                        return;
                    }
                    else{
                        Conn c=new Conn();
                        String querry1="UPDATE bank SET pin_no = '"+newpin+"' WHERE pin_no = '"+pinno+"'";
                        String querry2="UPDATE login SET pin_no = '"+newpin+"' WHERE pin_no = '"+pinno+"'";
                        String querry3="UPDATE signupthree SET pin_no = '"+newpin+"' WHERE pin_no = '"+pinno+"'";
                        c.s.executeUpdate(querry1);
                        c.s.executeUpdate(querry2);
                        c.s.executeUpdate(querry3);

                        JOptionPane.showMessageDialog(null, "PIN changed successfully!");
                        setVisible(false);
                        new Login().setVisible(true);
                    }
                }
            }
            else if(ae.getSource()==b2back){
                setVisible(false);
                new Login().setVisible(true);
            }
        }
        catch(Exception e){
            System.out.println(e);
            JOptionPane.showMessageDialog(null, "Something went wrong!");
        }
    }

    public static void main(String[] args) {
        new Pinchange("");
    }
}
