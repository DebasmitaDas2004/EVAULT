import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class SignupTwo extends JFrame implements ActionListener{
    
    JTextField t31pan,t31aadhar;
    JRadioButton t31senicitiyes,t31senicitino,t31existaccyes,t31existaccno;
    JButton b1;
    JComboBox t31relegion,t31category,t31eduquali,t31occupation,t31income;
    String formno;

    public SignupTwo(String formno) {
        this.formno=formno;
        setTitle("SIGN UP PAGE - 2");  

        JLabel t2=new JLabel("Aditional Details : Page 2");
        t2.setFont(new Font("Comic Sans MS",Font.BOLD,12));
        t2.setBounds(600, 20, 600, 40);
        add(t2);

        JLabel t3relegion=new JLabel("Religion : ");
        t3relegion.setFont(new Font("Raleway",Font.BOLD,18));
        t3relegion.setBounds(100, 100, 200, 30);
        add(t3relegion);

        String relarr[]={"others","Hindu","Muslim","Sikh","Khristan"};
        t31relegion=new JComboBox<>(relarr);
        t31relegion.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31relegion.setBounds(300, 100, 400, 30);
        add(t31relegion);

        JLabel t3category=new JLabel("Category :");
        t3category.setFont(new Font("Raleway",Font.BOLD,18));
        t3category.setBounds(100, 150, 600, 30);
        add(t3category);

        String catarr[]={"others","General","SC","ST","OBC-A","OBC-B"};
        t31category=new JComboBox<>(catarr);
        t31category.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31category.setBounds(300, 150, 400, 30);
        add(t31category);

        JLabel t3eduquali=new JLabel("Education :");
        t3eduquali.setFont(new Font("Raleway",Font.BOLD,18));
        t3eduquali.setBounds(100, 200, 600, 30);
        add(t3eduquali);

        String eduarr[]={"null","Post Graduate","Under Graduate","High Secondary","Intermediate","PHD","others"};
        t31eduquali=new JComboBox<>(eduarr);
        t31eduquali.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31eduquali.setBounds(300, 200, 400, 30);
        add(t31eduquali);

        JLabel t3occupation=new JLabel("Occupation :");
        t3occupation.setFont(new Font("Raleway",Font.BOLD,18));
        t3occupation.setBounds(100, 250, 600, 30);
        add(t3occupation);

        String occuarr[]={"null","Service","Business","Student","Retired","others"};
        t31occupation=new JComboBox<>(occuarr);
        t31occupation.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31occupation.setBounds(300, 250, 400, 30);
        add(t31occupation);

        JLabel t3pan=new JLabel("PAN no. :");
        t3pan.setFont(new Font("Raleway",Font.BOLD,18));
        t3pan.setBounds(100, 300, 600, 30);
        add(t3pan);

        t31pan =new JTextField();
        t31pan.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31pan.setBounds(300, 300, 400, 30);
        add(t31pan);

        JLabel t3aadhar=new JLabel("Aadhar no. :");
        t3aadhar.setFont(new Font("Raleway",Font.BOLD,18));
        t3aadhar.setBounds(100, 350, 600, 30);
        add(t3aadhar);

        t31aadhar =new JTextField();
        t31aadhar.setFont(new Font("Raleway",Font.BOLD,14));
        t31aadhar.setBounds(300, 350, 400, 30);
        add(t31aadhar);

        JLabel t3seniciti=new JLabel("Senior Citizen :");
        t3seniciti.setFont(new Font("Raleway",Font.BOLD,18));
        t3seniciti.setBounds(100, 400, 600, 30);
        add(t3seniciti);

        t31senicitiyes=new JRadioButton("Yes");
        t31senicitiyes.setFont(new Font("Raleway",Font.BOLD,14));
        t31senicitiyes.setBackground(Color.LIGHT_GRAY);
        t31senicitiyes.setBounds(300, 400, 180, 30);
        add(t31senicitiyes);
        t31senicitino=new JRadioButton("No");
        t31senicitino.setFont(new Font("Raleway",Font.BOLD,14));
        t31senicitino.setBackground(Color.LIGHT_GRAY);
        t31senicitino.setBounds(520, 400, 180, 30);
        add(t31senicitino);
        ButtonGroup t31senicity=new ButtonGroup();
        t31senicity.add(t31senicitiyes);
        t31senicity.add(t31senicitino);

        JLabel t3existacc=new JLabel("Existing A/C :");
        t3existacc.setFont(new Font("Raleway",Font.BOLD,18));
        t3existacc.setBounds(100, 450, 600, 30);
        add(t3existacc);

        t31existaccyes=new JRadioButton("Yes");
        t31existaccyes.setFont(new Font("Raleway",Font.BOLD,14));
        t31existaccyes.setBackground(Color.LIGHT_GRAY);
        t31existaccyes.setBounds(300, 450, 180, 30);
        add(t31existaccyes);
        t31existaccno=new JRadioButton("No");
        t31existaccno.setFont(new Font("Raleway",Font.BOLD,14));
        t31existaccno.setBackground(Color.LIGHT_GRAY);
        t31existaccno.setBounds(520, 450, 180, 30);
        add(t31existaccno);
        ButtonGroup t31existacc=new ButtonGroup();
        t31existacc.add(t31existaccyes);
        t31existacc.add(t31existaccno);

        JLabel t3income=new JLabel("Anual Income :");
        t3income.setFont(new Font("Raleway",Font.BOLD,18));
        t3income.setBounds(100, 500, 600, 30);
        add(t3income);

        String incarr[]={"null","0.1L to 2.5L","2.5L to 5L","5.1 to 10L","10.1L to 25L",">25.1L"};
        t31income=new JComboBox<>(incarr);
        t31income.setFont(new Font("Comic Sans MS",Font.BOLD,14));
        t31income.setBounds(300, 500, 400, 30);
        add(t31income);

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
        String relegion = (String)t31relegion.getSelectedItem();
        String category = (String)t31category.getSelectedItem();
        String occupation = (String)t31occupation.getSelectedItem();
        String eduquali = (String)t31eduquali.getSelectedItem();
        String pan=t31pan.getText();
        String aadhar=t31aadhar.getText();
        String seniciti=null;
        if(t31senicitiyes.isSelected()==true){
            seniciti="yes";
        }
        else if(t31senicitino.isSelected()==true){
            seniciti="no";
        }
        String existacc=null;
        if(t31existaccyes.isSelected()==true){
            existacc="yes";
        }
        else if(t31existaccno.isSelected()==true){
            existacc="no";
        }
        String income = (String)t31income.getSelectedItem();

        try{
            if(relegion.equals("")){
                JOptionPane.showMessageDialog(null, "name is a mandatory field !");
            }
            else if(category.equals("")){
                JOptionPane.showMessageDialog(null, "father's name is a mandatory field !");
            }
            else if(occupation.equals("")){
                JOptionPane.showMessageDialog(null, "dob is a mandatory field !");
            }
            else if(eduquali.equals("")){
                JOptionPane.showMessageDialog(null, "gender is a mandatory field !");
            }
            else if(pan.equals("")){
                JOptionPane.showMessageDialog(null, "email is a mandatory field !");
            }
            else if(aadhar.equals("")){
                JOptionPane.showMessageDialog(null, "marital is a mandatory field !");
            }
            else if(seniciti.equals("")){
                JOptionPane.showMessageDialog(null, "address is a mandatory field !");
            }
            else if(existacc.equals("")){
                JOptionPane.showMessageDialog(null, "city is a mandatory field !");
            }
            else if(income.equals("")){
                JOptionPane.showMessageDialog(null, "state is a mandatory field !");
            }
            else{
                Conn c=new Conn();
                String query="INSERT INTO signuptwo VALUES('"+formno+"','"+relegion+"','"+category+"','"+occupation+"','"+eduquali+"','"+pan+"','"+aadhar+"','"+seniciti+"','"+existacc+"','"+income+"')";
                c.s.executeUpdate(query);
                setVisible(false);
                new SignupThree(formno).setVisible(true);
            }
        }
        catch(Exception e){
            System.out.println(e);
            JOptionPane.showMessageDialog(null, "something went wrong!");
        }
   }

    public static void main(String[] args) {
        new SignupTwo("");
    }
}

