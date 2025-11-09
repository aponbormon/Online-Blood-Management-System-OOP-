import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class userlist
{
	userlist(){
		JFrame f= new JFrame ();
		
		
		
		ImageIcon support = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\list.png");
		JLabel imagesupport = new JLabel(support);
		imagesupport.setBounds(0,0,695,661);
		f.add(imagesupport);
		
		f.setSize (695,661);
f.setLayout(null);
f.setVisible(true);
f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);		
	
	
	}
	
	
	
	
}