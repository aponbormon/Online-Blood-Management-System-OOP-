
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.table.*;
import static javax.swing.JOptionPane.showMessageDialog;

public class SearchDonor implements ActionListener {

	Account[] accounts = new Account[100];// for storing accounts

	// labels
	JLabel lano, lbalance, opName, lname, laddress;

	// textfields
	JTextField accNo, balance, name, address;

	// textarea
	JTextArea display;

	// buttons
	JButton proceedInsert, back;

	// frame
	JFrame frame;

	SearchDonor(String user) {
		// create frame
		frame = new JFrame("Search Donor");

		back = new JButton("✖");//cross button
		back.setBounds(495, 30, 50, 25);
		frame.add(back);

		lano = new JLabel("Search By Blood Group");
		lano.setForeground(new Color(230, 238, 250));
		lano.setBounds(155, 60, 300, 25);// acount label
		frame.add(lano);

		opName = new JLabel();
		opName.setForeground(new Color(230, 238, 250));
		opName.setBounds(395, 120, 100, 25);// default label
		frame.add(opName);

		accNo = new JTextField(5);
		accNo.setBounds(155, 90, 100, 25);// account no text field
		frame.add(accNo);

		display = new JTextArea(5, 5);
		display.setBounds(35, 180, 380, 90);
		frame.add(display);

		proceedInsert = new JButton("Proceed");
		proceedInsert.setBounds(395, 150, 100, 25);
		frame.add(proceedInsert);

		// addActionListener
		back.addActionListener(this);
		proceedInsert.addActionListener(this);

		// frame properties
		// adjust size and set layout
		frame.setSize(624, 329);
		frame.setLocationRelativeTo(null);// to center screen gui
		frame.setLayout(null);
		frame.getContentPane().setBackground(new Color(138, 3, 3));// setting a background color
		frame.setVisible(true);
	}
	
	
	//---------------------Switch-----------------------
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == back) {
			frame.setVisible(false);

		}

		else if (e.getSource() == proceedInsert) {
			display.setVisible(false);
			String test = accNo.getText();
		
			Account a = this.searchAccount(test);

			switch(test){  
    //Case statements  
    case "A+": String A1[][] = {
								{ "Istiaq", "A+", "0163487638", "Bashundhara" },
								{ "Bondhon", "A+", "0163487638", "Bashundhra" },
								{ "Ashique", "A+", "014668758349", "Bashundhara" },
								{ "Titu", "A+", "0163487638", "Bashundhra" },
								{ "Rabby", "A+", "0163487638", "Bashundhra" },
								{ "Adri", "A+", "0134387638", "Kurmitola" },
								{ "Bishal", "A+", "0134387638", "Kurmitola" },
								{ "Sizan", "A+", "0134387638", "Kurmitola" },
								{ "Anik", "A+", "014654454543", "Kuril" },
								{ "Tasrif", "A+", "014654454543", "Kuril" },
								{ "sony", "A+", "01706144654", "Gulshan" },
								{ "Pranto", "A+", "01706144654", "Gulshan" },
								{ "Tomal", "A+", "01706144654", "Gulshan" },
								{ "Talha", "A+", "0163487638", "Norda" },
								{ "Jobayer", "A+", "0134387638", "Norda" },
								{ "Sohel", "A+", "01706144654", "Norda" },
								{ "Adnan", "A+", "014668758349", "Norda" },
								{ "Sihan", "A+", "014654454543", "Norda" },
						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(A1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(35, 180, 380, 90);
						frame.add(sp1); 
    break;  
    case "A-": String A2[][] = {
								{ "Bondhon", "A-", "0163487638", "Bashundhara" },
								{ "Paul", "A-", "0163487638", "Bashundhra" },
								{ "Ashique", "A-", "014668758349", "Bashundhara" },
								{ "Titu", "A-", "0163487638", "Bashundhra" },
								{ "Rabby", "A-", "0163487638", "Bashundhra" },
								{ "Adri", "A-", "0134387638", "Kurmitola" },
						        { "Bishal", "A-", "0134387638", "Kurmitola" },
								{ "Sizan", "A-", "0134387638", "Kurmitola" },
								{ "Anik", "A-", "014654454543", "Kuril" },
								{ "Tasrif", "A-", "014654454543", "Kuril" },
								{ "Talha", "A-", "0163487638", "Gulshan" },
								{ "Jobayer", "A-", "0134387638", "Gulshan" },
								{ "Sohel", "A-", "01706144654", "Gulshan" },
								{ "Adnan", "A-", "014668758349", "Gulshan" },
								{ "Sihan", "A-", "014654454543", "Gulshan" },
						};
						String column2[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt2 = new JTable(A2, column2);
						jt2.setBounds(30, 40, 200, 300);
						JScrollPane sp2 = new JScrollPane(jt2);
						sp2.setVisible(true);
						sp2.setBounds(35, 180, 380, 90);
						frame.add(sp2);  
    break;  
    case "AB+": String AB1[][] = {
								{ "Talha", "AB+", "0163487638", "Bashundhara" },
								{ "Jobayer", "AB+", "0134387638", "Bashundhara" },
								{ "Sohel", "AB+", "01706144654", "Bashundhara" },
								{ "Adnan", "AB+", "014668758349", "Bashundhara" },
								{ "Sihan", "AB+", "014654454543", "Bashundhara" },
								{ "Talha", "AB+", "0163487638", "Kurmitola" },
								{ "Jobayer", "AB+", "0134387638", "Kurmitola" },
								{ "Sohel", "AB+", "01706144654", "Kurmitola" },
								{ "Adnan", "AB+", "014668758349", "Kurmitola" },
								{ "Sihan", "AB+", "014654454543", "Kurmitola" },
								{ "Istiaq", "AB+", "0163487638", "Gulshan" },
								{ "Bondhon", "AB+", "0163487638", "Gulshan" },
								{ "Ashique", "AB+", "014668758349", "Gulshan" },
								{ "Titu", "AB+", "0163487638", "Gulshan" },
								{ "Rabby", "AB+", "0163487638", "Gulshan" },
								{ "Adri", "AB+", "0134387638", "Kuril" },
								{ "Sizan", "AB+", "0134387638", "Kuril" },
						};
						String column3[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt3 = new JTable(AB1, column3);
						jt3.setBounds(30, 40, 200, 300);
						JScrollPane sp3 = new JScrollPane(jt3);
						sp3.setVisible(true);
						sp3.setBounds(35, 180, 380, 90);
						frame.add(sp3);  
    break;  
	case "AB-": String AB2[][] = {
								{ "Istiaq", "AB-", "0163487638", "Bashundhara" },
								{ "Bondhon", "AB-", "0163487638", "Bashundhra" },
								{ "Ashique", "AB-", "014668758349", "Bashundhara" },
								{ "Titu", "AB-", "0163487638", "Bashundhra" },
								{ "Rabby", "AB-", "0163487638", "Bashundhra" },
								{ "Talha", "AB-", "0163487638", "Kuril" },
								{ "Jobayer", "AB-", "0134387638", "Kuril" },
								{ "Sohel", "AB-", "01706144654", "Kuril" },
								{ "Adnan", "AB-", "014668758349", "Kuril" },
								{ "Sihan", "AB-", "014654454543", "Kuril" },
								{ "Anik", "AB-", "014654454543", "Kurmitola" },
								{ "Tasrif", "AB-", "014654454543", "Kurmitola" },
								{ "Bondhon", "AB-", "0163487638", "Gulshan" },
								{ "Paul", "AB-", "0163487638", "Gulshan" },
								{ "Ashique", "AB-", "014668758349", "Gulshan" },
								{ "Titu", "AB-", "0163487638", "Gulshan" },
								{ "Rabby", "AB-", "0163487638", "Gulshan" },
						};
						String column4[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt4 = new JTable(AB2, column4);
						jt4.setBounds(30, 40, 200, 300);
						JScrollPane sp4 = new JScrollPane(jt4);
						sp4.setVisible(true);
						sp4.setBounds(35, 180, 380, 90);
						frame.add(sp4);  
    break;  
	case "B+": String B1[][] = {
								{ "Bondhon", "B+", "0163487638", "Bashundhara" },
								{ "Paul", "B+", "0163487638", "Bashundhra" },
								{ "Ashique", "B+", "014668758349", "Bashundhara" },
								{ "Titu", "B+", "0163487638", "Bashundhra" },
								{ "Rabby", "B+", "0163487638", "Bashundhra" },
								{ "Talha", "B+", "0163487638", "Kuril" },
								{ "Jobayer", "B+", "0134387638", "Kuril" },
								{ "Sohel", "B+", "01706144654", "Kuril" },
								{ "Adnan", "B+", "014668758349", "Kuril" },
								{ "Sihan", "B+", "014654454543", "Kuril" },
								{ "Adri", "B+", "0134387638", "Kurmitola" },
								{ "Sizan", "B+", "0134387638", "Kurmitola" },
								
								{ "Adri", "B+", "0134387638", "Gulshan" },
								{ "Sizan", "B+", "0134387638", "Gulshan" },
						};
						String column5[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt5 = new JTable(B1, column5);
						jt5.setBounds(30, 40, 200, 300);
						JScrollPane sp5 = new JScrollPane(jt5);
						sp5.setVisible(true);
						sp5.setBounds(35, 180, 380, 90);
						frame.add(sp5);  
    break;  
    case "B-": String B2[][] = {{ "Bondhon", "B-", "0163487638", "Bashundhara" },
								{ "Paul", "B-", "0163487638", "Bashundhra" },
								{ "Ashique", "B-", "014668758349", "Bashundhara" },
								{ "Titu", "B-", "0163487638", "Bashundhra" },
								{ "Rabby", "B-", "0163487638", "Bashundhra" },
								{ "Bondhon", "B-", "0163487638", "Gulshan" },
								{ "Paul", "B-", "0163487638", "Gulshan" },
								{ "Ashique", "B-", "014668758349", "Gulshan" },
								{ "Titu", "B-", "0163487638", "Gulshan" },
								{ "Rabby", "B-", "0163487638", "Gulshan" },
								{ "Talha", "B-", "0163487638", "Kuril" },
								{ "Jobayer", "B-", "0134387638", "Kuril" },
								{ "Sohel", "B-", "01706144654", "Kuril" },
								{ "Adnan", "B-", "014668758349", "Kuril" },
								{ "Sihan", "B-", "014654454543", "Kuril" },
								{ "Istiaq", "B-", "0163487638", "Kurmitola" },
								{ "Bondhon", "B-", "0163487638", "Kurmitola" },
								{ "Ashique", "B-", "014668758349", "Kurmitola" },
								{ "Titu", "B-", "0163487638", "Kurmitola" },
								{ "Rabby", "B-", "0163487638", "Kurmitola" },
						};
						String column6[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt6 = new JTable(B2, column6);
						jt6.setBounds(30, 40, 200, 300);
						JScrollPane sp6 = new JScrollPane(jt6);
						sp6.setVisible(true);
						sp6.setBounds(35, 180, 380, 90);
						frame.add(sp6);  
    break;
		
	case "O-": String O2[][] = {
								{ "Istiaq", "O-", "0163487638", "Bashundhara" },
								{ "Bondhon", "O-", "0163487638", "Bashundhara" },
								{ "Ashique", "O-", "014668758349", "Bashundhara" },
								{ "Titu", "O-", "0163487638", "Bashundhara" },
								{ "Rabby", "O-", "0163487638", "Bashundhara" },
								{ "Adri", "O-", "0134387638", "Kuril" },
								{ "Sizan", "O-", "0134387638", "Kuril" },
								{ "Talha", "O-", "0163487638", "Kurmitola" },
								{ "Jobayer", "O-", "0134387638", "Kurmitola" },
								{ "Sohel", "O-", "01706144654", "Kurmitola" },
								{ "Adnan", "O-", "014668758349", "Kurmitola" },
								{ "Sihan", "O-", "014654454543", "Kurmitola" },
								{ "Bondhon", "O-", "0163487638", "Gulshan" },
								{ "Paul", "O-", "0163487638", "Gulshan" },
								{ "Ashique", "O-", "014668758349", "Gulshan" },
								{ "Titu", "O-", "0163487638", "Gulshan" },
								{ "Rabby", "O-", "0163487638", "Gulshan" },
						};
						String column7[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt7 = new JTable(O2, column7);
						jt7.setBounds(30, 40, 200, 300);
						JScrollPane sp7 = new JScrollPane(jt7);
						sp7.setVisible(true);
						sp7.setBounds(35, 180, 380, 90);
						frame.add(sp7);  
    break;  
    case "O+": String O1[][] = {{ "Adri", "O+", "0134387638", " Bashundhara" },
								{ "Sizan", "O+", "0134387638", " Bashundhara" },
								{ "Talha", "O+", "0163487638", "Kuril" },
								{ "Jobayer", "O+", "0134387638", "Kuril" },
								{ "Sohel", "O+", "01706144654", "Kuril" },
								{ "Adnan", "O+", "014668758349", "Kuril" },
								{ "Sihan", "O+", "014654454543", "Kuril" },
								{ "Talha", "O+", "0163487638", "Kurmitola" },
								{ "Jobayer", "O+", "0134387638", "Kurmitola" },
								{ "Sohel", "O+", "01706144654", "Kurmitola" },
								{ "Adnan", "O+", "014668758349", "Kurmitola" },
								{ "Sihan", "O+", "014654454543", "Kurmitola" },
								{ "Anik", "O+", "014654454543", "Gulshan" },
								{ "Tasrif", "O+", "014654454543", "Gulshan" },
						};
						String column8[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt8 = new JTable(O1, column8);
						jt8.setBounds(30, 40, 200, 300);
						JScrollPane sp8 = new JScrollPane(jt8);
						sp8.setVisible(true);
						sp8.setBounds(35, 180, 380, 90);
						frame.add(sp8);  
    break;  
	
	
    
    
    default:	
		display.setVisible(true);
				display.setText("Sorry. Please Search In capital letter. A+,A-");
				display.setFont(new Font("Times New Roman", Font.BOLD, 19));  
    }  
		}
	}

	public Account searchAccount(String accNo)// function for searching an account
	{
		Account a = null;

		for (int i = 0; i < accounts.length; i++) {
			if (accounts[i] != null) {
				if (accounts[i].getAccNo().equals(accNo)) {
					a = accounts[i];
					break;
				}
			}
		}
		return a;
	}

	

}
