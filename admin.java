
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.imageio.ImageIO;

public class admin {
	JFrame f;
	JButton addSearch;
	JButton addDonor;
	JButton deleteDonor;
	JButton asUser;
	JButton Usersmember;
	JButton logout;

	admin() {
		JFrame f = new JFrame("Admin");
		JButton addSearch = new JButton("Search ");
		JButton addDonor = new JButton("Add Donor ");
		JButton deleteDonor = new JButton("Delete Donor");
		JButton asUser = new JButton("View As User");
		JButton Usersmember = new JButton("View  Usersmember");
		JButton logout = new JButton("Logout");

		addSearch.setBounds(100, 290, 160, 25);
		addDonor.setBounds(100, 320, 160, 25);
		deleteDonor.setBounds(100, 350, 160, 25);
		asUser.setBounds(100, 380, 160, 25);
		Usersmember.setBounds(100, 410, 160, 25);
		logout.setBounds(100, 495, 160, 25);

		f.add(addSearch);
		f.add(addDonor);
		f.add(deleteDonor);
		f.add(asUser);
		f.add(Usersmember);
		f.add(logout);

		JLabel admin;
		admin = new JLabel("Admin");
		admin.setBounds(100, 225, 160, 25);
		admin.setFont(new Font("Arial", Font.PLAIN, 18));
		f.add(admin);

		JLabel title;
		title = new JLabel("BLOOD FOR LIFE");
		title.setBounds(550, 10, 160, 25);
		title.setFont(new Font("Arial", Font.PLAIN, 18));
		f.add(title);

		JLabel moto;
		moto = new JLabel("A single drop of blood can make a huge difference");
		moto.setBounds(440, 35, 410, 25);
		moto.setFont(new Font("Arial", Font.PLAIN, 18));
		f.add(moto);

		JTextField t2;// Left box
		t2 = new JTextField();
		t2.setBounds(295, 70, 450, 450);
		// f.add(t2);

		ImageIcon graph1 = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\graph1.png");
		JLabel imagegraph1 = new JLabel(graph1);
		imagegraph1.setBounds(295, 70, 450, 225);
		f.add(imagegraph1);

		ImageIcon photo = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\picture2.png");
		JLabel imagephoto = new JLabel(photo);
		imagephoto.setBounds(295, 295, 450, 225);
		f.add(imagephoto);

		JTextField t3; // Right image
		t3 = new JTextField();
		t3.setBounds(745, 70, 450, 450);
		// f.add(t3);

		JTextField t4; // under image support box
		t4 = new JTextField();
		t4.setBounds(2, 540, 1246, 110);
		// f.add(t4);

		ImageIcon support = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\support.png");
		JLabel imagesupport = new JLabel(support);
		imagesupport.setBounds(2, 540, 1246, 110);
		f.add(imagesupport);

		ImageIcon img = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\picture1.png");
		JLabel imagelabel = new JLabel(img);
		imagelabel.setBounds(745, 70, 450, 450);
		f.add(imagelabel);

		ImageIcon joker = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\admin.png");
		JLabel imagejoker = new JLabel(joker);
		imagejoker.setBounds(100, 70, 160, 140);
		f.add(imagejoker);

		// addActionListener
		addDonor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Add Donor password----
				if (e.getSource() == addDonor) {
					new AddDonor("text");

				}
			}
		});

		addSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Add Donor password----
				if (e.getSource() == addSearch) {
					new SearchDonor("Search");

				}
			}
		});

		deleteDonor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Add Donor password----
				if (e.getSource() == deleteDonor) {
					new DelectDonor("Delect Donor");

				}
			}
		});

		asUser.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Add Donor password----
				if (e.getSource() == asUser) {
					new user();
					f.setVisible(false);

				}
			}
		});

		logout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Add Donor password----
				if (e.getSource() == logout) {
					new form();
					f.setVisible(false);
				}
			}
		});
		
		Usersmember.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// Add Donor password----
				if (e.getSource() == Usersmember) {
					new userlist();
					
				}
			}
		});

		// add 2nd image

		f.setSize(1250, 720);
		f.setLayout(null);
		f.setVisible(true);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.getContentPane().setBackground(new Color(255,186,186));// setting a background color
		f.setLocationRelativeTo(null);

	}

}