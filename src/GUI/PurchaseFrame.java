package GUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import Implement.*;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class PurchaseFrame extends JFrame {

	private JPanel contentPane;
	private JTextField idTxt;
	private JTextField nameTxt;
	private JTextField changeTxt;
	private JTextArea orderArea;
	private final ButtonGroup buttonGroup = new ButtonGroup();

	private Order currentOrder = new Order("Customer", LocalDate.now().toString());
	private String addedItemsText = "";

	public PurchaseFrame() {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 573);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblChoose = new JLabel("Choose Item:");
		lblChoose.setBounds(21, 25, 102, 16);
		contentPane.add(lblChoose);

		JLabel changeLbl = new JLabel("Enter Portion Size:");
		changeLbl.setBounds(21, 211, 140, 16);
		contentPane.add(changeLbl);

		JLabel lblId = new JLabel("Enter item id:");
		lblId.setBounds(21, 124, 102, 16);
		contentPane.add(lblId);

		JLabel lblName = new JLabel("Enter item name:");
		lblName.setBounds(21, 170, 128, 16);
		contentPane.add(lblName);

		JRadioButton rbBurger = new JRadioButton("Burger");
		buttonGroup.add(rbBurger);
		rbBurger.setSelected(true);
		rbBurger.setBounds(47, 53, 102, 23);
		contentPane.add(rbBurger);

		rbBurger.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				changeLbl.setText("Enter Portion Size:");
			}
		});

		JRadioButton rbDrink = new JRadioButton("Drink");
		buttonGroup.add(rbDrink);
		rbDrink.setBounds(159, 53, 102, 23);
		contentPane.add(rbDrink);

		rbDrink.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				changeLbl.setText("Is Cold? Yes/No:");
			}
		});

		JRadioButton rbDessert = new JRadioButton("Dessert");
		buttonGroup.add(rbDessert);
		rbDessert.setBounds(273, 53, 102, 23);
		contentPane.add(rbDessert);

		rbDessert.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				changeLbl.setText("Milk Or Chocolate?");
			}
		});

		idTxt = new JTextField();
		idTxt.setBounds(168, 119, 130, 26);
		contentPane.add(idTxt);

		nameTxt = new JTextField();
		nameTxt.setBounds(168, 165, 130, 26);
		contentPane.add(nameTxt);

		changeTxt = new JTextField();
		changeTxt.setBounds(168, 203, 130, 26);
		contentPane.add(changeTxt);

		JLabel warningTxt = new JLabel(" ");
		warningTxt.setBounds(168, 257, 243, 16);
		contentPane.add(warningTxt);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(21, 335, 369, 123);
		contentPane.add(scrollPane);

		orderArea = new JTextArea();
		scrollPane.setViewportView(orderArea);

		JButton addBtn = new JButton("Add");
		addBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (idTxt.getText().isEmpty() || nameTxt.getText().isEmpty() || changeTxt.getText().isEmpty()) {
					warningTxt.setText("Please fill all the blanks!");
					return; }

				int id;

				try {
				id = Integer.parseInt(idTxt.getText());
				} catch (NumberFormatException ex) {
					warningTxt.setText("Please enter a valid id.");
					return;}

				String name = nameTxt.getText();
				String property = changeTxt.getText();
				
	  MenuItem item = FoodOrderSystem.searchMenuItem(id);

				if (item == null || !item.getName().equalsIgnoreCase(name)) {
					warningTxt.setText("Please choose an item from the menu.");
					return;
				}

				if (rbBurger.isSelected()) {
					if (!(item instanceof Burger)) {
						warningTxt.setText("Please choose an item from the menu.");
						return;
					}

					Burger b = (Burger)item;

					if (!checkPortion(b.getPortionSize(), property)) {
						warningTxt.setText("Please choose an item from the menu.");
						return;
					}
				}

				else if (rbDessert.isSelected()) {
					if (!(item instanceof Dessert)) {
						warningTxt.setText("Please choose an item from the menu.");
						return;
					}

					Dessert d = (Dessert)item;

					if (!d.getMilkOrChocolate().equalsIgnoreCase(property)) {
						warningTxt.setText("Please choose an item from the menu.");
						return;
					}
				}

				else if (rbDrink.isSelected()) {
					if (!(item instanceof Drink)) {
						warningTxt.setText("Please choose an item from the menu.");
						return;
					}

					Drink d = (Drink)item;

					if (!checkCold(d.isCold(), property)) {
						warningTxt.setText("Please choose an item from the menu.");
						return;
					}
				}
				if (!item.isAvailable()) {
					warningTxt.setText("This item is out of stock.");
					return;
				}

				currentOrder.addItem(item);

				addedItemsText += item.toString() + "\n";

				orderArea.setText("Added items: \n" + addedItemsText);
				warningTxt.setText("Item added.");
			}
		});
		addBtn.setBounds(90, 252, 75, 29);
		contentPane.add(addBtn);

		JButton purchaseBtn = new JButton("Purchase");
		purchaseBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				if (addedItemsText.isEmpty()) {
					warningTxt.setText("Please add an item first.");
					return;
				}

				FoodOrderSystem.addOrder(currentOrder);

				orderArea.setText(
						"Purchase completed successfully! \n" +
						"Purchased items: \n" +
						addedItemsText +
						"Total Price: " + currentOrder.calculateTotalPrice() + " TL"
				);

				warningTxt.setText("Purchased.");

				new Order("Customer", LocalDate.now().toString());
				addedItemsText = "";
			}
		});
		purchaseBtn.setBounds(6, 252, 88, 29);
		contentPane.add(purchaseBtn);
		
		JButton menu = new JButton("Menu");
		menu.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				MenuFrame mf = new MenuFrame(PurchaseFrame.this);
				mf.setVisible(true);
				setVisible(false);
			}
		});
		menu.setBounds(46, 294, 88, 29);
		contentPane.add(menu);
		}

	private boolean checkPortion(String menuPortion, String enteredPortion) {
		if (menuPortion.equalsIgnoreCase(enteredPortion)) {
			return true;
		}

		if (menuPortion.equalsIgnoreCase("Small") && enteredPortion.equalsIgnoreCase("s")) {
			return true;
		}

		if (menuPortion.equalsIgnoreCase("Medium") && enteredPortion.equalsIgnoreCase("m")) {
			return true;
		}

		if (menuPortion.equalsIgnoreCase("Large") && enteredPortion.equalsIgnoreCase("l")) {
			return true;
		}

		return false;
	}

	private boolean checkCold(boolean menuCold, String entered) {
		if (menuCold && entered.equalsIgnoreCase("yes")) {
			return true;
		}

		if (!menuCold && entered.equalsIgnoreCase("no")) {
			return true;
		}

		return false;
	}
}