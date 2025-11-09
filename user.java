
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.*;

public class user {
	user() {
		JFrame f = new JFrame();
		// home button
		JButton home = new JButton("Home");
		home.setBounds(10, 310, 200, 40);
		home.setFont(new Font("Arial", Font.PLAIN, 18));
		f.add(home);

		// User button
		JButton ID = new JButton();
		ID.setBounds(10, 260, 200, 40);
		ID.setFont(new Font("Arial", Font.PLAIN, 18));
		//f.add(ID);

		// blood group drop down box
		String dropitem[] = { "Blood Group", "A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-" };
		JComboBox combo = new JComboBox(dropitem);
		combo.setFont(new Font("Arial", Font.PLAIN, 18));
		combo.setBounds(10, 360, 200, 40);
		f.add(combo);

		// Area drop down box
		String dropitem1[] = { "Select Area", "Bashundhara", "Kurmitola", "Kuril", "Gulshan" };
		JComboBox combo1 = new JComboBox(dropitem1);
		combo1.setFont(new Font("Arial", Font.PLAIN, 18));
		combo1.setBounds(10, 410, 200, 40);
		f.add(combo1);

		// Logout Button--------
		JButton logout = new JButton("Logout");
		logout.setBounds(10, 510, 200, 40);
		logout.setFont(new Font("Arial", Font.PLAIN, 18));
		f.add(logout);

		// Previous Button--------
		JButton backbutton = new JButton("Previous");
		backbutton.setBounds(950, 510, 130, 40);
		backbutton.setFont(new Font("Arial", Font.PLAIN, 18));
		f.add(backbutton);

		// Next Button--------
		JButton nextbutton = new JButton("Next");
		nextbutton.setBounds(1100, 510, 130, 40);
		nextbutton.setFont(new Font("Arial", Font.PLAIN, 18));
		f.add(nextbutton);

		// search Button--------
		JButton search = new JButton("Search");
		search.setBounds(510, 510, 150, 40);
		search.setFont(new Font("Arial", Font.PLAIN, 18));
		f.add(search);

		// Refresh Button--------
		JButton refresh = new JButton("Refresh");
		refresh.setBounds(680, 510, 150, 40);
		refresh.setFont(new Font("Arial", Font.PLAIN, 18));
		f.add(refresh);

		// Refresh button event-------------
		refresh.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// forgot password----
				if (e.getSource() == refresh) {
					f.setVisible(false);
					new user();

				}
			}
		});

		// logout button-------------
		logout.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// forgot password----
				if (e.getSource() == logout) {
					f.setVisible(false);
					new form();
				}
			}
		});

		// Search button-------------
		search.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// a+ EVENT----
				if (combo.getSelectedItem() == "A+" && combo1.getSelectedItem() == "Bashundhara") {

					if (e.getSource() == search) {

						// A+ && Bashundhara
						String data1[][] = {
								{ "Istiaq", "A+", "0163487638", "Bashundhara" },
								{ "Bondhon", "A+", "0163487638", "Bashundhra" },
								{ "Ashique", "A+", "014668758349", "Bashundhara" },
								{ "Titu", "A+", "0163487638", "Bashundhra" },
								{ "Rabby", "A+", "0163487638", "Bashundhra" },
						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A+ EVENT----
				else if (combo.getSelectedItem() == "A+" && combo1.getSelectedItem() == "Kurmitola") {

					if (e.getSource() == search) {
						// A+ && Kurmitola
						String data1[][] = {
								{ "Adri", "A+", "0134387638", "Kurmitola" },
								{ "Bishal", "A+", "0134387638", "Kurmitola" },
								{ "Sizan", "A+", "0134387638", "Kurmitola" },

						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A+ EVENT----
				else if (combo.getSelectedItem() == "A+" && combo1.getSelectedItem() == "Kuril") {

					if (e.getSource() == search) {
						// A+ && Kuril
						String data1[][] = {

								{ "Anik", "A+", "014654454543", "Kuril" },

								{ "Tasrif", "A+", "014654454543", "Kuril" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A+ EVENT----
				else if (combo.getSelectedItem() == "A+" && combo1.getSelectedItem() == "Gulshan") {

					if (e.getSource() == search) {
						// A+ && Gulshan
						String data1[][] = {

								{ "sony", "A+", "01706144654", "Gulshan" },

								{ "Pranto", "A+", "01706144654", "Gulshan" },
								{ "Tomal", "A+", "01706144654", "Gulshan" },
						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A+ EVENT----
				else if (combo.getSelectedItem() == "A+" && combo1.getSelectedItem() == "Norda") {

					if (e.getSource() == search) {
						// A+ && Norda
						String data1[][] = {

								{ "Talha", "A+", "0163487638", "Norda" },
								{ "Jobayer", "A+", "0134387638", "Norda" },
								{ "Sohel", "A+", "01706144654", "Norda" },
								{ "Adnan", "A+", "014668758349", "Norda" },
								{ "Sihan", "A+", "014654454543", "Norda" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A- EVENT----
				else if (combo.getSelectedItem() == "A-" && combo1.getSelectedItem() == "Bashundhara") {

					if (e.getSource() == search) {
						// A- && Bashundhara
						String data1[][] = {
								{ "Bondhon", "A-", "0163487638", "Bashundhara" },
								{ "Paul", "A-", "0163487638", "Bashundhara" },
								{ "Ashique", "A-", "014668758349", "Bashundhara" },
								{ "Titu", "A-", "0163487638", "Bashundhara" },
								{ "Rabby", "A-", "0163487638", "Bashundhara" },
						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A- EVENT----
				else if (combo.getSelectedItem() == "A-" && combo1.getSelectedItem() == "Kurmitola") {

					if (e.getSource() == search) {

						// A- && Kurmitola
						String data1[][] = {

								{ "Adri", "A-", "0134387638", "Kurmitola" },
								{ "Bishal", "A-", "0134387638", "Kurmitola" },
								{ "Sizan", "A-", "0134387638", "Kurmitola" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A- EVENT----
				else if (combo.getSelectedItem() == "A-" && combo1.getSelectedItem() == "Kuril") {

					if (e.getSource() == search) {

						// A- && Kuril
						String data1[][] = {

								{ "Anik", "A-", "014654454543", "Kuril" },
								{ "Tasrif", "A-", "014654454543", "Kuril" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A- EVENT----
				else if (combo.getSelectedItem() == "A-" && combo1.getSelectedItem() == "Gulshan") {

					if (e.getSource() == search) {

						// A- && Gulshan
						String data1[][] = {

								{ "Talha", "A-", "0163487638", "Gulshan" },
								{ "Jobayer", "A-", "0134387638", "Gulshan" },
								{ "Sohel", "A-", "01706144654", "Gulshan" },
								{ "Adnan", "A-", "014668758349", "Gulshan" },
								{ "Sihan", "A-", "014654454543", "Gulshan" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A- EVENT----
				else if (combo.getSelectedItem() == "AB+" && combo1.getSelectedItem() == "Bashundhara") {

					if (e.getSource() == search) {

						// AB+ && Bashundhara
						String data1[][] = {

								{ "Talha", "AB+", "0163487638", "Bashundhara" },
								{ "Jobayer", "AB+", "0134387638", "Bashundhara" },
								{ "Sohel", "AB+", "01706144654", "Bashundhara" },
								{ "Adnan", "AB+", "014668758349", "Bashundhara" },
								{ "Sihan", "AB+", "014654454543", "Bashundhara" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// A- EVENT----
				else if (combo.getSelectedItem() == "AB+" && combo1.getSelectedItem() == "Kurmitola") {

					if (e.getSource() == search) {

						// AB+ && Kurmitola
						String data1[][] = {

								{ "Talha", "AB+", "0163487638", "Kurmitola" },
								{ "Jobayer", "AB+", "0134387638", "Kurmitola" },
								{ "Sohel", "AB+", "01706144654", "Kurmitola" },
								{ "Adnan", "AB+", "014668758349", "Kurmitola" },
								{ "Sihan", "AB+", "014654454543", "Kurmitola" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				}

				// start A- EVENT----
				else if (combo.getSelectedItem() == "AB+" && combo1.getSelectedItem() == "Gulshan") {

					if (e.getSource() == search) {

						// AB+ && Gulshan
						String data1[][] = {
								{ "Istiaq", "AB+", "0163487638", "Gulshan" },
								{ "Bondhon", "AB+", "0163487638", "Gulshan" },
								{ "Ashique", "AB+", "014668758349", "Gulshan" },
								{ "Titu", "AB+", "0163487638", "Gulshan" },
								{ "Rabby", "AB+", "0163487638", "Gulshan" },
						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "AB+" && combo1.getSelectedItem() == "Kuril") {

					if (e.getSource() == search) {

						// AB+ && Kuril
						String data1[][] = {

								{ "Adri", "AB+", "0134387638", "Kuril" },
								{ "Sizan", "AB+", "0134387638", "Kuril" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "AB-" && combo1.getSelectedItem() == "Bashundhara") {

					if (e.getSource() == search) {

						// AB- && Bashundhara

						String data1[][] = {
								{ "Istiaq", "AB-", "0163487638", "Bashundhara" },
								{ "Bondhon", "AB-", "0163487638", "Bashundhra" },
								{ "Ashique", "AB-", "014668758349", "Bashundhara" },
								{ "Titu", "AB-", "0163487638", "Bashundhra" },
								{ "Rabby", "AB-", "0163487638", "Bashundhra" },
						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "AB-" && combo1.getSelectedItem() == "Kuril") {

					if (e.getSource() == search) {

						// AB- && Kuril
						String data1[][] = {

								{ "Talha", "AB-", "0163487638", "Kuril" },
								{ "Jobayer", "AB-", "0134387638", "Kuril" },
								{ "Sohel", "AB-", "01706144654", "Kuril" },
								{ "Adnan", "AB-", "014668758349", "Kuril" },
								{ "Sihan", "AB-", "014654454543", "Kuril" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "AB-" && combo1.getSelectedItem() == "Kurmitola") {

					if (e.getSource() == search) {

						// AB- && Kurmitola
						String data1[][] = {

								{ "Anik", "AB-", "014654454543", "Kurmitola" },
								{ "Tasrif", "AB-", "014654454543", "Kurmitola" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "AB-" && combo1.getSelectedItem() == "Gulshan") {

					if (e.getSource() == search) {

						// AB- && Gulshan
						String data1[][] = {
								{ "Bondhon", "AB-", "0163487638", "Gulshan" },
								{ "Paul", "AB-", "0163487638", "Gulshan" },
								{ "Ashique", "AB-", "014668758349", "Gulshan" },
								{ "Titu", "AB-", "0163487638", "Gulshan" },
								{ "Rabby", "AB-", "0163487638", "Gulshan" },
						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "B+" && combo1.getSelectedItem() == "Bashundhara") {

					if (e.getSource() == search) {

						// B+ && Bashundhara
						String data1[][] = {
								{ "Bondhon", "B+", "0163487638", "Bashundhara" },
								{ "Paul", "B+", "0163487638", "Bashundhra" },
								{ "Ashique", "B+", "014668758349", "Bashundhara" },
								{ "Titu", "B+", "0163487638", "Bashundhra" },
								{ "Rabby", "B+", "0163487638", "Bashundhra" },
						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "B+" && combo1.getSelectedItem() == "Kuril") {

					if (e.getSource() == search) {

						// B+ && Kuril
						String data1[][] = {

								{ "Talha", "B+", "0163487638", "Kuril" },
								{ "Jobayer", "B+", "0134387638", "Kuril" },
								{ "Sohel", "B+", "01706144654", "Kuril" },
								{ "Adnan", "B+", "014668758349", "Kuril" },
								{ "Sihan", "B+", "014654454543", "Kuril" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "B+" && combo1.getSelectedItem() == "Kurmitola") {

					if (e.getSource() == search) {

						// B+ && Kurmitola
						String data1[][] = {

								{ "Adri", "B+", "0134387638", "Kurmitola" },
								{ "Sizan", "B+", "0134387638", "Kurmitola" },

						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "B+" && combo1.getSelectedItem() == "Gulshan") {

					if (e.getSource() == search) {

						// B+ && Gulshan
						String data1[][] = {

								{ "Adri", "B+", "0134387638", "Gulshan" },
								{ "Sizan", "B+", "0134387638", "Gulshan" },

						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "B-" && combo1.getSelectedItem() == "Bashundhara") {

					if (e.getSource() == search) {

						// B- && Bashundhara
						String data1[][] = {
								{ "Bondhon", "B-", "0163487638", "Bashundhara" },
								{ "Paul", "B-", "0163487638", "Bashundhra" },
								{ "Ashique", "B-", "014668758349", "Bashundhara" },
								{ "Titu", "B-", "0163487638", "Bashundhra" },
								{ "Rabby", "B-", "0163487638", "Bashundhra" },
						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "B-" && combo1.getSelectedItem() == "Gulshan") {

					if (e.getSource() == search) {

						// B- && Gulshan
						String data1[][] = {
								{ "Bondhon", "B-", "0163487638", "Gulshan" },
								{ "Paul", "B-", "0163487638", "Gulshan" },
								{ "Ashique", "B-", "014668758349", "Gulshan" },
								{ "Titu", "B-", "0163487638", "Gulshan" },
								{ "Rabby", "B-", "0163487638", "Gulshan" },
						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "B-" && combo1.getSelectedItem() == "Gulshan") {

					if (e.getSource() == search) {

						// B- && Gulshan
						String data1[][] = {
								{ "Bondhon", "B-", "0163487638", "Gulshan" },
								{ "Paul", "B-", "0163487638", "Gulshan" },
								{ "Ashique", "B-", "014668758349", "Gulshan" },
								{ "Titu", "B-", "0163487638", "Gulshan" },
								{ "Rabby", "B-", "0163487638", "Gulshan" },
						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "B-" && combo1.getSelectedItem() == "Kuril") {

					if (e.getSource() == search) {

						// B- && Kuril
						String data1[][] = {

								{ "Talha", "B-", "0163487638", "Kuril" },
								{ "Jobayer", "B-", "0134387638", "Kuril" },
								{ "Sohel", "B-", "01706144654", "Kuril" },
								{ "Adnan", "B-", "014668758349", "Kuril" },
								{ "Sihan", "B-", "014654454543", "Kuril" },

						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "B-" && combo1.getSelectedItem() == "Kurmitola") {

					if (e.getSource() == search) {

						// B- && Kurmitola
						String data1[][] = {
								{ "Istiaq", "B-", "0163487638", "Kurmitola" },
								{ "Bondhon", "B-", "0163487638", "Kurmitola" },
								{ "Ashique", "B-", "014668758349", "Kurmitola" },
								{ "Titu", "B-", "0163487638", "Kurmitola" },
								{ "Rabby", "B-", "0163487638", "Kurmitola" },
						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "O-" && combo1.getSelectedItem() == "Bashundhara") {

					if (e.getSource() == search) {

						// O- && Bashundhara
						String data1[][] = {
								{ "Istiaq", "O-", "0163487638", "Bashundhara" },
								{ "Bondhon", "O-", "0163487638", "Bashundhara" },
								{ "Ashique", "O-", "014668758349", "Bashundhara" },
								{ "Titu", "O-", "0163487638", "Bashundhara" },
								{ "Rabby", "O-", "0163487638", "Bashundhara" },

						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "O-" && combo1.getSelectedItem() == "Kuril") {

					if (e.getSource() == search) {

						// O- && Kuril
						String data1[][] = {

								{ "Adri", "O-", "0134387638", "Kuril" },
								{ "Sizan", "O-", "0134387638", "Kuril" },

						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "O-" && combo1.getSelectedItem() == "Kurmitola") {

					if (e.getSource() == search) {

						// O- && Kurmitola
						String data1[][] = {

								{ "Talha", "O-+", "0163487638", "Kurmitola" },
								{ "Jobayer", "O-+", "0134387638", "Kurmitola" },
								{ "Sohel", "O-+", "01706144654", "Kurmitola" },
								{ "Adnan", "O-+", "014668758349", "Kurmitola" },
								{ "Sihan", "O-+", "014654454543", "Kurmitola" },

						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "O-" && combo1.getSelectedItem() == "Gulshan") {

					if (e.getSource() == search) {

						// O- && Gulshan
						String data1[][] = {
								{ "Bondhon", "O-", "0163487638", "Gulshan" },
								{ "Paul", "O-", "0163487638", "Gulshan" },
								{ "Ashique", "O-", "014668758349", "Gulshan" },
								{ "Titu", "O-", "0163487638", "Gulshan" },
								{ "Rabby", "O-", "0163487638", "Gulshan" },
						};
						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "O+" && combo1.getSelectedItem() == "Bashundhara") {

					if (e.getSource() == search) {

						// O+ && Bashundhara
						String data1[][] = {

								{ "Adri", "O+", "0134387638", " Bashundhara" },
								{ "Sizan", "O+", "0134387638", " Bashundhara" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "O+" && combo1.getSelectedItem() == "Kuril") {

					if (e.getSource() == search) {

						// O+ && Kuril
						String data1[][] = {

								{ "Talha", "O+", "0163487638", "Kuril" },
								{ "Jobayer", "O+", "0134387638", "Kuril" },
								{ "Sohel", "O+", "01706144654", "Kuril" },
								{ "Adnan", "O+", "014668758349", "Kuril" },
								{ "Sihan", "O+", "014654454543", "Kuril" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "O+" && combo1.getSelectedItem() == "Kurmitola") {

					if (e.getSource() == search) {

						// O+ && Kurmitola
						String data1[][] = {

								{ "Talha", "O+", "0163487638", "Kurmitola" },
								{ "Jobayer", "O+", "0134387638", "Kurmitola" },
								{ "Sohel", "O+", "01706144654", "Kurmitola" },
								{ "Adnan", "O+", "014668758349", "Kurmitola" },
								{ "Sihan", "O+", "014654454543", "Kurmitola" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

				// start A- EVENT----
				else if (combo.getSelectedItem() == "O+" && combo1.getSelectedItem() == "Gulshan") {

					if (e.getSource() == search) {

						// O+ && Gulshan
						String data1[][] = {

								{ "Anik", "O+", "014654454543", "Gulshan" },

								{ "Tasrif", "O+", "014654454543", "Gulshan" },

						};

						String column1[] = { "Name", "Blood Group", "Number", "Address" };
						JTable jt1 = new JTable(data1, column1);
						jt1.setBounds(30, 40, 200, 300);
						JScrollPane sp1 = new JScrollPane(jt1);
						sp1.setVisible(true);
						sp1.setBounds(240, 170, 700, 340);
						f.add(sp1);
					}
				} // end

			}
		});

		// Next button event-------------
		nextbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// forgot password----
				if (e.getSource() == nextbutton) {
					f.setVisible(false);
					new user();

				}
			}
		});
		
		// HOME button event-------------
		home.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// forgot password----
				if (e.getSource() == home) {
					f.setVisible(false);
					new Frame1();

				}
			}
		});
		
		// HOME button event-------------
		backbutton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				// forgot password----
				if (e.getSource() == backbutton) {
					f.setVisible(false);
					new Frame1();

				}
			}
		});

		// add image-----------
		ImageIcon img = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\add.png");
		JLabel imagelabel = new JLabel(img);
		imagelabel.setBounds(950, 170, 280, 300);
		f.add(imagelabel);

		// top image-----------
		ImageIcon img2 = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\BloodForLife.png");
		JLabel imageadd = new JLabel(img2);
		imageadd.setBounds(0, 0, 1250, 150);
		f.add(imageadd);

		// support image-----------
		ImageIcon imgs1 = new ImageIcon("E:\\AIUB HW\\JAVA\\Final Project\\picture\\support.png");
		JLabel imgs = new JLabel(imgs1);
		imgs.setBounds(-1, 575, 1250, 120);
		f.add(imgs);

		f.getContentPane().setBackground(new Color(255,186,186));// setting a background color

		f.setSize(1250, 720);
		f.setLayout(null);
		f.setVisible(true);
		f.setLocationRelativeTo(null);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
}