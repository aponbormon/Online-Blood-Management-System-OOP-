
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.table.*;
import static javax.swing.JOptionPane.showMessageDialog;

public class DelectDonor implements ActionListener {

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

	DelectDonor(String user) {
		// create frame
		frame = new JFrame("Delect Donor");

		back = new JButton("✖");
		back.setBounds(495, 30, 50, 25);
		frame.add(back);

		lano = new JLabel("Blood Group");
		lano.setForeground(new Color(230, 238, 250));
		lano.setBounds(155, 60, 100, 25);// acount label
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

	public boolean deleteAccount(String accNo)// deleting an account
	{
		boolean test = false;

		for (int i = 0; i < accounts.length; i++) {
			if (accounts[i] != null) {
				if (accounts[i].getAccNo().equals(accNo)) {
					accounts[i] = null;
					test = true;
					break;
				}
			}
		}
		return test;
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == back) {
			frame.setVisible(false);

		}

		if (e.getSource() == proceedInsert) {
			String test = accNo.getText();

			boolean isDeleted = this.deleteAccount(test);

			if (isDeleted == true) {
				display.setText("Account deleted successfully.");
				display.setFont(new Font("Times New Roman", Font.BOLD, 19));
			} else {
				display.setText("Account could not be deleted.");
				display.setFont(new Font("Times New Roman", Font.BOLD, 19));
			}
		}
	}
}
