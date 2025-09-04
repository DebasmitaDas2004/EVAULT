import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;

public class SignupThree extends JFrame implements ActionListener{

    JRadioButton t31acctypesa,t31acctypefa,t31acctypeca,t31acctypera;
    JButton b1,b2;
    JCheckBox t31servicereq1,t31servicereq2,t31servicereq3,t31servicereq4,t31servicereq5,t31servicereq6,t31dec;
    String formno;

    public SignupThree(String formno) {
        this.formno=formno;
        setTitle("SIGN UP PAGE - 3");  

        JLabel t2=new JLabel("Account Details : Page 3");
        t2.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        t2.setBounds(600, 20, 600, 40);
        add(t2);

        JLabel t3acctype=new JLabel("Account type : ");
        t3acctype.setFont(new Font("Raleway",Font.BOLD,18));
        t3acctype.setBounds(100, 100, 200, 30);
        add(t3acctype);

        t31acctypesa=new JRadioButton("Savings Accont");
        t31acctypesa.setFont(new Font("Raleway",Font.BOLD,14));
        t31acctypesa.setBackground(Color.LIGHT_GRAY);
        t31acctypesa.setBounds(100, 150, 180, 30);
        add(t31acctypesa);
        t31acctypefa=new JRadioButton("Fixed Deposite Account");
        t31acctypefa.setFont(new Font("Raleway",Font.BOLD,14));
        t31acctypefa.setBackground(Color.LIGHT_GRAY);
        t31acctypefa.setBounds(400, 150, 180, 30);
        add(t31acctypefa);
        t31acctypeca=new JRadioButton("Current Account");
        t31acctypeca.setFont(new Font("Raleway",Font.BOLD,14));
        t31acctypeca.setBackground(Color.LIGHT_GRAY);
        t31acctypeca.setBounds(100, 200, 180, 30);
        add(t31acctypeca);
        t31acctypera=new JRadioButton("Reccuring Deposite Account");
        t31acctypera.setFont(new Font("Raleway",Font.BOLD,14));
        t31acctypera.setBackground(Color.LIGHT_GRAY);
        t31acctypera.setBounds(400, 200, 180, 30);
        add(t31acctypera);
        ButtonGroup t31senicity=new ButtonGroup();
        t31senicity.add(t31acctypesa);
        t31senicity.add(t31acctypefa);
        t31senicity.add(t31acctypeca);
        t31senicity.add(t31acctypera);

        JLabel t3cardno=new JLabel("Card number :");
        t3cardno.setFont(new Font("Raleway",Font.BOLD,18));
        t3cardno.setBounds(100, 250, 600, 30);
        add(t3cardno);

        JLabel t3carddumyno=new JLabel("XXXX-XXXX-XXXX-2004");
        t3carddumyno.setFont(new Font("Raleway",Font.BOLD,18));
        t3carddumyno.setBounds(300, 250, 400, 30);
        add(t3carddumyno);

        JLabel t3pinno=new JLabel("PIN number :");
        t3pinno.setFont(new Font("Raleway",Font.BOLD,18));
        t3pinno.setBounds(100, 300, 600, 30);
        add(t3pinno);

        JLabel t3pindumyno=new JLabel("XXXX");
        t3pindumyno.setFont(new Font("Raleway",Font.BOLD,18));
        t3pindumyno.setBounds(300, 300, 400, 30);
        add(t3pindumyno);

        JLabel t3servicereq=new JLabel("Service Required :");
        t3servicereq.setFont(new Font("Raleway",Font.BOLD,18));
        t3servicereq.setBounds(100, 350, 600, 30);
        add(t3servicereq);

        t31servicereq1=new JCheckBox("ATM Card :");
        t31servicereq1.setFont(new Font("Raleway",Font.BOLD,14));
        t31servicereq1.setBackground(Color.LIGHT_GRAY);
        t31servicereq1.setBounds(100, 400, 180, 30);
        add(t31servicereq1);
        t31servicereq2=new JCheckBox("Internet Banking :");
        t31servicereq2.setFont(new Font("Raleway",Font.BOLD,14));
        t31servicereq2.setBackground(Color.LIGHT_GRAY);
        t31servicereq2.setBounds(400, 400, 180, 30);
        add(t31servicereq2);
        t31servicereq3=new JCheckBox("Mobile Banking :");
        t31servicereq3.setFont(new Font("Raleway",Font.BOLD,14));
        t31servicereq3.setBackground(Color.LIGHT_GRAY);
        t31servicereq3.setBounds(100, 450, 180, 30);
        add(t31servicereq3);
        t31servicereq4=new JCheckBox("Email Alerts :");
        t31servicereq4.setFont(new Font("Raleway",Font.BOLD,14));
        t31servicereq4.setBackground(Color.LIGHT_GRAY);
        t31servicereq4.setBounds(400, 450, 180, 30);
        add(t31servicereq4);
        t31servicereq5=new JCheckBox("Cheque Book :");
        t31servicereq5.setFont(new Font("Raleway",Font.BOLD,14));
        t31servicereq5.setBackground(Color.LIGHT_GRAY);
        t31servicereq5.setBounds(100, 500, 180, 30);
        add(t31servicereq5);
        t31servicereq6=new JCheckBox("E-Statement :");
        t31servicereq6.setFont(new Font("Raleway",Font.BOLD,14));
        t31servicereq6.setBackground(Color.LIGHT_GRAY);
        t31servicereq6.setBounds(400, 500, 180, 30);
        add(t31servicereq6);

        t31dec=new JCheckBox("I hereby declaire that above entered details are correct to the best of my knowledge.");
        t31dec.setFont(new Font("Raleway",Font.BOLD,10));
        t31dec.setBackground(Color.LIGHT_GRAY);
        t31dec.setBounds(100, 550, 600, 30);
        add(t31dec);

        b1=new JButton("SUBMIT");
        b1.setBounds(250, 600, 100, 30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);

        b2=new JButton("CANCEL");
        b2.setBounds(380, 600, 100, 30);
        b2.setBackground(Color.BLACK);
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        add(b2);

        setLayout(null);

        getContentPane().setBackground(Color.LIGHT_GRAY);
        setSize(800, 700);
        setVisible(true);
        setLocation(350,100);
    }

    public void actionPerformed(ActionEvent ae){

        String acctype=null,cardno=null,pinno=null,servicereq="",dec="";

        if(ae.getSource()==b1){

            if(t31acctypesa.isSelected()==true){
                acctype="Savings Account";
            }
            else if(t31acctypefa.isSelected()==true){
                acctype="Fixed Deposite Account";
            }
            else if(t31acctypeca.isSelected()==true){
                acctype="Current Account";
            }
            else if(t31acctypera.isSelected()==true){
                acctype="Recurring Deposite Account";
            }

            Random r=new Random();
            cardno=""+Math.abs((r.nextLong() % 90000000L)+5040936000000000L);
            pinno=""+Math.abs((r.nextLong() % 9000L)+1000L);

            if(t31servicereq1.isSelected()==true){
                servicereq=servicereq + " ATM Card ";
            }
            else if(t31servicereq2.isSelected()==true){
                servicereq=servicereq + " Internet Banking ";
            }
            else if(t31servicereq3.isSelected()==true){
                servicereq=servicereq + " Mobile Banking ";
            }
            else if(t31servicereq2.isSelected()==true){
                servicereq=servicereq + " Email Alert ";
            }
            else if(t31servicereq2.isSelected()==true){
                servicereq=servicereq + " Cheque Book ";
            }
            else if(t31servicereq2.isSelected()==true){
                servicereq=servicereq + " E-Statement ";
            }

            if(t31dec.isSelected()==true){
                dec="declared";
            }

            try{
                if(acctype.equals("")){
                    JOptionPane.showMessageDialog(null, "Account Type is a mandatory field !");
                }
                if(dec.equals("")){
                    JOptionPane.showMessageDialog(null, "Declare the above details true !");
                }
                else{
                    Conn c=new Conn();
                    String query="INSERT INTO signupthree VALUES('"+formno+"','"+acctype+"','"+cardno+"','"+pinno+"','"+servicereq+"','"+dec+"')";

                    String query2="INSERT INTO login VALUES('"+formno+"','"+cardno+"','"+pinno+"')";

                    JOptionPane.showMessageDialog(null, "Please remember your Card and Pin no.\n Your Card no. : "+cardno+"\nYour Pin no. : "+pinno);

                    c.s.executeUpdate(query);
                    c.s.executeUpdate(query2);

                    setVisible(false);
                    new Deposite(pinno).setVisible(true);
                }
            }
            catch(Exception e){
                System.out.println(e);
                JOptionPane.showMessageDialog(null, "something went wrong!");
            }

        }
        else if(ae.getSource()==b2){
            setVisible(false);
            new Login().setVisible(true);
        }

   }

    public static void main(String[] args) {
        new SignupThree("");
    }
}

