package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener{
    JButton rules, back;
    JTextField tfname;
    Login(){
        getContentPane().setBackground(new Color(182, 208, 226));
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/login.jpeg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0,0, 500, 500);
        add(image);
        
        
        JLabel heading = new JLabel("Simple Minds");
        heading.setBounds(650, 60, 300, 45);
        heading.setFont(new Font("Mongolian Baiti",Font.BOLD,40));
        heading.setForeground(Color.BLUE);
        add(heading);
        
        
        JLabel name = new JLabel("Enter your name");
        name.setBounds(710, 150, 300, 20);
        name.setFont(new Font("Mongolian Baiti",Font.BOLD,18));
        name.setForeground(Color.black);
        add(name);
        
        
        tfname = new JTextField();
        tfname.setBounds(635, 200, 300, 25);
        tfname.setFont(new Font("Times new Roman", Font.BOLD,20));
        add(tfname);
        
        
        rules = new JButton("Rules");
        rules.setBounds(635, 270, 120, 25);
        rules.setBackground(Color.pink);
        rules.setForeground(Color.white);
        rules.addActionListener(this);
        add(rules);
        
        
        back = new JButton("Back");
        back.setBounds(815, 270, 120, 25);
        back.setBackground(Color.pink);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);
        
        setSize(1000, 500);
        setLocation(100,100);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==rules){
            String name= tfname.getText();
            setVisible(false);
            new Rules(name);
        }else if(ae.getSource()==back){
            setVisible(false);
        }
    }
    public static void main(String[] args){
        new Login();
    }
}
