
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.table.*;

public class form {
	ID id1, id2,id3,id4;
	ID ids[];

	form() {
		JFrame f = new JFrame();
		id1 = new ID("Borno", "1234");
		id2 = new ID("Utsho", "1234");
		id3 = new ID("Apon", "1234");
		id4 = new ID("Shelong", "1234");
		ids = new ID[4];
		ids[0] = id1;
		ids[1] = id2;
		ids[2] = id3;
		ids[3] = id4;

		// sign in to your account-------
		JLabel acc = new JLabel("Blood For Life");
		acc.setBounds(50, 35, 350, 35);
		acc.setFont(new Font("Arial", Font.PLAIN, 30));
		acc.setForeground(new Color(21, 52, 80));
		f.add(acc);

		// username------
		JTextField tvalue = new JTextField();
		tvalue.setBounds(50, 115, 280, 40);
		tvalue.setForeground(new Color(21, 52, 80));
		f.add(tvalue);

		// usename lebel
		JLabel ulabel = new JLabel("Username");
		ulabel.setBounds(50, 90, 280, 17);
		ulabel.setFont(new Font("Arial", Font.PLAIN, 18));
		ulabel.setForeground(new Color(21, 52, 80));
		f.add(ulabel);

		// password------
		JPasswordField value = new JPasswordField();// hide password
		value.setBounds(50, 200, 280, 40);
		f.add(value);

		// login button----
		JButton log = new JButton("Login");
		log.setBounds(50, 290, 120, 40);
		// Color log = new Color(235, 35, 123);
		log.setBackground(new Color(21, 52, 80));
		log.setForeground(new Color(143, 188, 219));
		f.add(log);

		// signup button----
		JButton signup = new JButton("Sign up");
		signup.setBounds(210, 290, 120, 40);
		signup.setBackground(new Color(21, 52, 80));
		signup.setForeground(new Color(143, 188, 219));
		f.add(signup);

		// password lebel
		JLabel plabel = new JLabel("Password");
		plabel.setBounds(50, 180, 80, 17);
		plabel.setFont(new Font("Arial", Font.PLAIN, 18));
		plabel.setForeground(new Color(21, 52, 80));
		f.add(plabel);

		// right side--------
		// Need lebel
		JLabel needlabel = new JLabel("Need");
		needlabel.setBounds(525, 180, 45, 17);
		needlabel.setFont(new Font("Arial", Font.PLAIN, 18));
		needlabel.setForeground(new Color(21, 52, 80));
		f.add(needlabel);

		// some Help button----
		JButton somehelp = new JButton("Some Help?");
		somehelp.setBounds(525, 200, 120, 40);
		somehelp.setBackground(new Color(21, 52, 80));
		somehelp.setForeground(new Color(143, 188, 219));
		f.add(somehelp);

		// forgot lebel
		JLabel forgot = new JLabel("Forgot?");
		forgot.setBounds(525, 268, 70, 17);
		forgot.setFont(new Font("Arial", Font.PLAIN, 18));
		forgot.setForeground(new Color(21, 52, 80));
		f.add(forgot);

		// your pass----
		JButton yourpass = new JButton("Your Password");
		yourpass.setBounds(525, 290, 120, 40);
		yourpass.setBackground(new Color(21, 52, 80));
		yourpass.setForeground(new Color(143, 188, 219));
		f.add(yourpass);

		// right side image
		ImageIcon image = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\form.png");
		JLabel imagelabel = new JLabel(image);
		imagelabel.setBounds(500, 0, 300, 400);
		f.add(imagelabel);

		// f.setLocation(300, 100);

		f.setSize(800, 400);
		f.setLayout(null);
		f.setVisible(true);
		f.setLocationRelativeTo(null);
		f.getContentPane().setBackground(new Color(255,123,123));// setting a background color
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		log.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (e.getSource() == log) {
					String user = tvalue.getText();
					String pass = value.getText();
					int flag = 0;

					if (user.equals("admin") && pass.equals("admin")) {
						f.setVisible(false);
						new admin();
					}
					if (user.isEmpty() == false && pass.isEmpty() == false) {
						for (int i = 0; i < ids.length; i++) {
							if (ids[i] != null) {
								if (user.equals(ids[i].getUsername()) && pass.equals(ids[i].getPassword())) {
									flag = 1;
									break;
								}
							}
						}
						if (flag == 1) {
							f.setVisible(false);
							new Frame1();
						}
					}

					else {
						showMessageDialog(null, "Invalid Username and password!");
					}
				}

			}
		});

		// forgot Password-------------
		yourpass.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// forgot password----
				if (e.getSource() == yourpass) {
					showMessageDialog(null, "Username:Borno | password:1234");
				}
			}
		});
		
		somehelp.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// forgot password----
				if (e.getSource() == somehelp) {
					showMessageDialog(null, "Sorry We Can not Help yet");
				}
			}
		});

		
		 //-----------Sign Up---------------
		  signup.addActionListener(new ActionListener()
		  {
		  public void actionPerformed(ActionEvent e)
		  {
		  //forgot password----
		  if(e.getSource()==signup)
		  {
		  f.setVisible(false);
		  new Sign_up();
		  }
		  }
		  });
		 
	}
}