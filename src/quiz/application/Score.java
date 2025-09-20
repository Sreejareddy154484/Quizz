
package quiz.application;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Score extends JFrame implements ActionListener{
    
    Score(String name, int score){
        setBounds(300, 25, 750, 550);
        getContentPane().setBackground(new Color(182, 208, 226));
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/score.png"));
        Image i2=i1.getImage().getScaledInstance(300, 250, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(25, 150, 300, 250);
        add(image);
        
        JLabel heading=new JLabel("Thankyou "+name+" for playing");
        heading.setBounds(45, 30, 700, 30);
        heading.setFont(new Font("Mongolian Baiti",Font.PLAIN,26));
        add(heading);
        
        JLabel lblscore = new JLabel("Your score is "+ score);
        lblscore.setBounds(400, 200, 300, 30);
        lblscore.setFont(new Font("Mongolian Baiti",Font.BOLD,26));
        lblscore.setForeground(Color.black);
        add(lblscore);
        
        JButton submit = new JButton("Play Again");
        submit.setBounds(430, 270, 120, 30);
        submit.setBackground(Color.pink);
        submit.setForeground(Color.white);
        submit.addActionListener(this);
        add(submit);
        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Login();
    }
    public static void main(String[] args){
        new Score("User", 0);
    }
}
