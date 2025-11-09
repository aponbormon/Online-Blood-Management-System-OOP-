import javax.swing.*;
import java.awt.*;  
import java.awt.event.*;  
import static javax.swing.JOptionPane.showMessageDialog;

public class Sign_up
{
	Sign_up()
	{
		JFrame f = new JFrame("Sign Up");
		
		//titel-------
		JLabel name= new JLabel("Sign Up Your Account");
		name.setBounds(50,35,350,40);
		name.setFont(new Font("Arial", Font.PLAIN, 35));
		f.add(name);
		
		
		//--------------------label-----------------------------
		//Name-------
		JLabel namef= new JLabel("Your Name");
		namef.setBounds(50,150,100,35);
		namef.setFont(new Font("Arial", Font.PLAIN, 15));
		f.add(namef);
		
		//email-------
		JLabel emailf= new JLabel("Your Email Adress");
		emailf.setBounds(50,220,200,35);
		emailf.setFont(new Font("Arial", Font.PLAIN, 15));
		f.add(emailf);
		
		//Gender-------
		JLabel genderf= new JLabel("Your Gender");
		genderf.setBounds(50,290,200,35);
		genderf.setFont(new Font("Arial", Font.PLAIN, 15));
		f.add(genderf);
		
		//Date of birth-------
		JLabel dobf= new JLabel("Your Date of birth");
		dobf.setBounds(50,360,200,35);
		dobf.setFont(new Font("Arial", Font.PLAIN, 15));
		f.add(dobf);
		
		//Blood Group-------
		JLabel bgf= new JLabel("Your Blood Group");
		bgf.setBounds(50,430,200,35);
		bgf.setFont(new Font("Arial", Font.PLAIN, 15));
		f.add(bgf);
		
		//Mobile Number-------
		JLabel numberf= new JLabel("Your Mobile Number");
		numberf.setBounds(50,500,200,35);
		numberf.setFont(new Font("Arial", Font.PLAIN, 15));
		f.add(numberf);
		
		
		//--------------------TextFeild-----------------------------
		//name TextField------		
		JTextField tname= new JTextField();
		tname.setBounds(50,180,280,30);
		f.add(tname);
		
		//Email TextField------
		JTextField temail= new JTextField();
		temail.setBounds(50,250,280,30);
		f.add(temail);
		
		//gender TextField------
		JTextField tgender= new JTextField();
		tgender.setBounds(50,320,180,30);
		f.add(tgender);
		
		//Date of birth TextField------
		JTextField tdob= new JTextField();
		tdob.setBounds(50,390,180,30);
		f.add(tdob);
		
		//Blood group TextField------
		JTextField tbloodgroup= new JTextField();
		tbloodgroup.setBounds(50,460,180,30);
		f.add(tbloodgroup);
		
		//Number TextField------
		JTextField tnumber= new JTextField();
		tnumber.setBounds(50,530,180,30);
		f.add(tnumber);
		
		//----------------------button-------------------------------
		//register Button
		JButton register = new JButton("Register");
		register.setBounds(50,590,120,40);
		f.add(register);
		
		//Back Button
		JButton back = new JButton("Back");
		back.setBounds(210,590,120,40);
		f.add(back);
		
		
		//---------------view board----------------
		JTextArea tboard= new JTextArea();
		tboard.setFont(new Font("Arial", Font.PLAIN, 15));
		tboard.setBounds(350,180,230,280);
		f.add(tboard);
		
		
	
        
		
		f.setLocation(300, 100);
		f.setSize(605,700);
		f.setLayout(null);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.getContentPane().setBackground(new Color(255,123,123));// setting a background color
		f.setVisible(true);
		
		
		//Register---------------
		register.addActionListener(new ActionListener()
		{  
			public void actionPerformed(ActionEvent e)
				{  
					//forgot password----
					if(e.getSource()==register)
					{
						String data= "Name: "+ tname.getText()+
						"\n"+"Email Adress: "+temail.getText()+
						"\n"+"Gender: "+tgender.getText()+
						"\n"+"Date of Birth: "+tdob.getText()+
						"\n"+"Blood Group: "+tbloodgroup.getText()+
						"\n"+"Number: "+tnumber.getText();
						
						tboard.setText(data);
						tboard.setVisible(true);
						
					}
				}  
		}); 
		
		//back---------------
		back.addActionListener(new ActionListener()
		{  
			public void actionPerformed(ActionEvent e)
				{  
					//forgot password----
					if(e.getSource()==back)
					{
						f.setVisible(false);
						new form();					
					}
				}  
		}); 
		
		
		
		
	}
}