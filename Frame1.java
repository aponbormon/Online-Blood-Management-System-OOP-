import javax.swing.*; 
import java.awt.*;  
import java.awt.event.*;  
import static javax.swing.JOptionPane.showMessageDialog;
import java.awt.Color;
import java.awt.Font;
public class Frame1 implements ActionListener {  
    
	JFrame f;
	
	JLabel homepage;

	
	
    JButton logoutButton; 
	JButton nextButton;
	JButton donatingBlood;
	JButton exitButton;
	JButton homeButton;
	
	ImageIcon image;
	
    Frame1(){  
        f= new JFrame("Blood Bank"); 
		
          
        logoutButton=new JButton("Logout");  
        logoutButton.setBounds(175,500,90,50);  
       // logoutButton.addActionListener(this);
		logoutButton.setFont(new Font("Batang",Font.BOLD,15));
		logoutButton.setFocusable(false);
		
		homeButton=new JButton("Hopme");  
        homeButton.setBounds(575,500,90,50);  
       // logoutButton.addActionListener(this);
		homeButton.setFont(new Font("Batang",Font.BOLD,15));
		homeButton.setFocusable(false);
		
		exitButton=new JButton("LogOut");  
        exitButton.setBounds(775,500,100,50);  
       exitButton.addActionListener(this);
		exitButton.setFont(new Font("Batang",Font.BOLD,15));
		exitButton.setFocusable(false);
		
		
		image= new ImageIcon("BloodBank.jpg");
		homepage= new JLabel();
		homepage.setIcon(image);
		
		nextButton=new JButton("Next");  
        nextButton.setBounds(285,500,70,50);  
      //  nextButton.addActionListener(this);
		nextButton.setFont(new Font("Batang",Font.BOLD,15));
		nextButton.setFocusable(false);
		
		donatingBlood=new JButton("Search Blood");  
        donatingBlood.setBounds(385,500, 220,50);  
        donatingBlood.addActionListener(this);
		donatingBlood.setFont(new Font("Batang",Font.BOLD,15));
		donatingBlood.setFocusable(false);
		
		ImageIcon topimage = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\BloodForLife.png");
		JLabel top = new JLabel(topimage);
		top.setBounds(0,0,1250,150);
		
		ImageIcon midimage = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\midphoto.png");
		JLabel mid = new JLabel(midimage);
		mid.setBounds(0,150,1250,450);
		
		ImageIcon supportbox = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\support.png");
		JLabel lSupport = new JLabel(supportbox);
		lSupport.setBounds(0,560,1250,120);
		
		
		
		//f.add(logoutButton);
		//f.add(nextButton);
		f.add(donatingBlood);
		f.add(exitButton);
		//f.add(nextButton);
		f.add(lSupport);
		f.add(top);
		f.add(mid);
		//frame1.add(homepage);
		
		
		f.setSize(1250,720);
		f.getContentPane().setBackground (new Color(255,123,123));
		f.setLocationRelativeTo(null);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setLayout(null);
        f.setVisible(true); 
		
    }

    public void actionPerformed(ActionEvent e) {  
         
        if(e.getSource()==exitButton)
		{  
				f.setVisible(false);
				new form();
			
			
        } 
		else if(e.getSource()==donatingBlood)
		{  
		    f.setVisible(false);
				new user();	
        } 		
    }  
	
}