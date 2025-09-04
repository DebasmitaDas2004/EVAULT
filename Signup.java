import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import com.toedter.calendar.*;

public class Signup extends JFrame implements ActionListener{
    int random;
    JTextField t31name,t31fname,t31email,t31address,t31city,t31state,t31pincode;
    JDateChooser t31dob;
    JRadioButton t31gendermale,t31genderfemale,t31married,t31unmarried;
    JButton b1;

    public Signup() {
        setTitle("SIGN UP");  


        Random ran=new Random();
        random=ran.nextInt(9000) + 1000;

        JLabel t1=new JLabel("Application Form no. : "+random);
        t1.setFont(new Font("Comic Sans MS",Font.BOLD,22));
        t1.setBounds(250, 20, 600, 40);
        add(t1);

        JLabel t2=new JLabel("Personal Details : Page 1");
        t2.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        t2.setBounds(600, 20, 600, 40);
        add(t2);

        JLabel t3name=new JLabel("NAME : ");
        t3name.setFont(new Font("Raleway",Font.BOLD,18));
        t3name.setBounds(100, 100, 200, 30);
        add(t3name);

        t31name =new JTextField();
        t31name.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31name.setBounds(300, 100, 400, 30);
        add(t31name);

        JLabel t3fname=new JLabel("Father's name :");
        t3fname.setFont(new Font("Raleway",Font.BOLD,18));
        t3fname.setBounds(100, 150, 600, 30);
        add(t3fname);

        t31fname =new JTextField();
        t31fname.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31fname.setBounds(300, 150, 400, 30);
        add(t31fname);

        JLabel t3dob=new JLabel("Date of Birth :");
        t3dob.setFont(new Font("Raleway",Font.BOLD,18));
        t3dob.setBounds(100, 200, 600, 30);
        add(t3dob);

        t31dob=new JDateChooser();
        t31dob.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31dob.setBounds(300, 200, 400, 30);
        add(t31dob);

        JLabel t3gender=new JLabel("Gender :");
        t3gender.setFont(new Font("Raleway",Font.BOLD,18));
        t3gender.setBounds(100, 250, 600, 30);
        add(t3gender);

        t31gendermale=new JRadioButton("Male");
        t31gendermale.setFont(new Font("Raleway",Font.BOLD,14));
        t31gendermale.setBackground(Color.LIGHT_GRAY);
        t31gendermale.setBounds(300, 250, 180, 30);
        add(t31gendermale);
        t31genderfemale=new JRadioButton("Female");
        t31genderfemale.setFont(new Font("Raleway",Font.BOLD,14));
        t31genderfemale.setBackground(Color.LIGHT_GRAY);
        t31genderfemale.setBounds(520, 250, 180, 30);
        add(t31genderfemale);
        ButtonGroup t31gender=new ButtonGroup();
        t31gender.add(t31gendermale);
        t31gender.add(t31genderfemale);

        JLabel t3email=new JLabel("Email address :");
        t3email.setFont(new Font("Raleway",Font.BOLD,18));
        t3email.setBounds(100, 300, 600, 30);
        add(t3email);

        t31email =new JTextField();
        t31email.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31email.setBounds(300, 300, 400, 30);
        add(t31email);

        JLabel t3marital=new JLabel("Marital status :");
        t3marital.setFont(new Font("Raleway",Font.BOLD,18));
        t3marital.setBounds(100, 350, 600, 30);
        add(t3marital);

        t31married=new JRadioButton("Married");
        t31married.setFont(new Font("Raleway",Font.BOLD,14));
        t31married.setBackground(Color.LIGHT_GRAY);
        t31married.setBounds(300, 350, 180, 30);
        add(t31married);
        t31unmarried=new JRadioButton("Unmarried");
        t31unmarried.setFont(new Font("Raleway",Font.BOLD,14));
        t31unmarried.setBackground(Color.LIGHT_GRAY);
        t31unmarried.setBounds(520, 350, 180, 30);
        add(t31unmarried);
        ButtonGroup t31marital=new ButtonGroup();
        t31marital.add(t31married);
        t31marital.add(t31unmarried);

        JLabel t3address=new JLabel("Address :");
        t3address.setFont(new Font("Raleway",Font.BOLD,18));
        t3address.setBounds(100, 400, 600, 30);
        add(t3address);

        t31address =new JTextField();
        t31address.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31address.setBounds(300, 400, 400, 30);
        add(t31address);

        JLabel t3city=new JLabel("City :");
        t3city.setFont(new Font("Raleway",Font.BOLD,18));
        t3city.setBounds(100, 450, 600, 30);
        add(t3city);

        t31city =new JTextField();
        t31city.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31city.setBounds(300, 450, 400, 30);
        add(t31city);

        JLabel t3state=new JLabel("State :");
        t3state.setFont(new Font("Raleway",Font.BOLD,18));
        t3state.setBounds(100, 500, 600, 30);
        add(t3state);

        t31state =new JTextField();
        t31state.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31state.setBounds(300, 500, 400, 30);
        add(t31state);

        JLabel t3pincode=new JLabel("Pin Code :");
        t3pincode.setFont(new Font("Raleway",Font.BOLD,18));
        t3pincode.setBounds(100, 550, 600, 30);
        add(t3pincode);

        t31pincode =new JTextField();
        t31pincode.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31pincode.setBounds(300, 550, 400, 30);
        add(t31pincode);

        b1=new JButton("Next");
        b1.setBounds(650, 600, 70, 30);
        b1.setBackground(Color.BLACK);
        b1.setForeground(Color.LIGHT_GRAY);
        b1.addActionListener(this);
        add(b1);

        setLayout(null);

        getContentPane().setBackground(Color.LIGHT_GRAY);
        setSize(800, 680);
        setVisible(true);
        setLocation(350,100);
    }

    public void actionPerformed(ActionEvent ae){
        String formno=String.valueOf(random);
        String name=t31name.getText();
        String fname=t31fname.getText();
        String dob = ((JTextField)t31dob.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(t31gendermale.isSelected()==true){
            gender="Male";
        }
        else if(t31genderfemale.isSelected()==true){
            gender="Female";
        }
        String email=t31email.getText();
        String marital=null;
        if(t31married.isSelected()==true){
            marital="Married";
        }
        else if(t31unmarried.isSelected()==true){
            marital="Unmarried";
        }
        String address=t31address.getText();
        String city=t31city.getText();
        String state=t31state.getText();
        String pincode=t31pincode.getText();

        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "name is a mandatory field !");
            }
            else if(fname.equals("")){
                JOptionPane.showMessageDialog(null, "father's name is a mandatory field !");
            }
            else if(dob.equals("")){
                JOptionPane.showMessageDialog(null, "dob is a mandatory field !");
            }
            else if(gender.equals("")){
                JOptionPane.showMessageDialog(null, "gender is a mandatory field !");
            }
            else if(email.equals("")){
                JOptionPane.showMessageDialog(null, "email is a mandatory field !");
            }
            else if(marital.equals("")){
                JOptionPane.showMessageDialog(null, "marital is a mandatory field !");
            }
            else if(address.equals("")){
                JOptionPane.showMessageDialog(null, "address is a mandatory field !");
            }
            else if(city.equals("")){
                JOptionPane.showMessageDialog(null, "city is a mandatory field !");
            }
            else if(state.equals("")){
                JOptionPane.showMessageDialog(null, "state is a mandatory field !");
            }
            else if(pincode.equals("")){
                JOptionPane.showMessageDialog(null, "pincode is a mandatory field !");
            }
            else{
                Conn c=new Conn();
                String query="INSERT INTO signup VALUES('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+state+"','"+pincode+"')";
                c.s.executeUpdate(query);

                setVisible(false);
                new SignupTwo(formno).setVisible(true);
            }
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "something went wrong!");
            System.out.println(e);
        }
   }

    public static void main(String[] args) {
        new Signup();
    }
}

