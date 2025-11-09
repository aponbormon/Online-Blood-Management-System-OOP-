
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.table.*;

public class AddDonor implements ActionListener {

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

	AddDonor(String user) {
		// create frame
		frame = new JFrame("AddDonor");

		// construct components
		lname = new JLabel("Name");
		lname.setForeground(new Color(230, 238, 250));
		lname.setBounds(35, 60, 100, 25);// acount label
		frame.add(lname);

		lano = new JLabel("Blood Group");
		lano.setForeground(new Color(230, 238, 250));
		lano.setBounds(155, 60, 100, 25);// acount label
		frame.add(lano);

		lbalance = new JLabel("Mobile Number");
		lbalance.setForeground(new Color(230, 238, 250));
		lbalance.setBounds(275, 60, 150, 25);// balance label
		frame.add(lbalance);

		laddress = new JLabel("Address");
		laddress.setForeground(new Color(230, 238, 250));
		laddress.setBounds(395, 60, 100, 25);// balance label
		frame.add(laddress);

		opName = new JLabel();
		opName.setForeground(new Color(230, 238, 250));
		opName.setBounds(395, 120, 100, 25);// default label
		frame.add(opName);

		accNo = new JTextField(5);
		accNo.setBounds(155, 90, 100, 25);// account no text field
		frame.add(accNo);

		balance = new JTextField(5);
		balance.setBounds(275, 90, 100, 25);// balace text field
		frame.add(balance);

		name = new JTextField(5);
		name.setBounds(35, 90, 100, 25);// account no text field
		frame.add(name);

		address = new JTextField(5);
		address.setBounds(395, 90, 100, 25);// balace text field
		frame.add(address);

		display = new JTextArea(5, 5);
		display.setBounds(35, 180, 380, 90);
		frame.add(display);

		proceedInsert = new JButton("Proceed");
		proceedInsert.setBounds(395, 150, 100, 25);
		frame.add(proceedInsert);

		back = new JButton("✖");
		back.setBounds(495, 30, 50, 25);
		frame.add(back);

		// addActionListener

		proceedInsert.addActionListener(this);
		back.addActionListener(this);

		// frame properties
		// adjust size and set layout
		frame.setSize(624, 329);
		frame.setLocationRelativeTo(null);// to center screen gui
		frame.setLayout(null);
		frame.getContentPane().setBackground(new Color(138, 3, 3));// setting a background color
		frame.setVisible(true);
	}

	public void addAccount(Account a)// function for adding an account to the array
	{
		int count = 0;

		for (int i = 0; i < accounts.length; i++) {
			if (accounts[i] == null) {
				accounts[i] = a;
				count++;
				break;
			}
		}
		if (count == 0) {
			display.setText("Account can not be added.");
			display.setFont(new Font("Times New Roman", Font.BOLD, 19));
		} else {
			display.setText("Account added successfully.");
			display.setFont(new Font("Times New Roman", Font.BOLD, 19));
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

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == back) {
			frame.setVisible(false);
			// new admin();
		}

		if (e.getSource() == proceedInsert) {
			String accNam = name.getText();
			String accNum = accNo.getText();
			String bal = balance.getText();
			String ADD = balance.getText();

			if (accNam.isEmpty() == false && accNum.isEmpty() == false && bal.isEmpty() == false
					&& ADD.isEmpty() == false) {
				if (searchAccount(accNum) == null) {
					Account a = new Account(accNam, accNum, bal, ADD);
					this.addAccount(a);
				} else {
					JOptionPane.showMessageDialog(null,
							"An account already exists with that Account No. " + accNum + ". Try again");
				}
			} else {
				JOptionPane.showMessageDialog(null, "Please enter valid information in the fields");
			}

		}

	}
}
