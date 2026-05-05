package GUI;

import Implement.*;
import Interface.StockManageable;
import Implement.FoodOrderSystem;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

public class MenuFrame extends JFrame {

	private JPanel contentPane;

	public MenuFrame(PurchaseFrame pf) {

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 582, 590);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("I'm lovin it !");
		lblNewLabel.setFont(new Font("Lucida Grande", Font.PLAIN, 22));
		lblNewLabel.setBounds(199, 23, 175, 40);
		contentPane.add(lblNewLabel);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(227, 75, 336, 470);
		contentPane.add(scrollPane);

		JTextArea textArea = new JTextArea();
		scrollPane.setViewportView(textArea);

		JButton loadMenuBt = new JButton("Load Menus");
		loadMenuBt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!FoodOrderSystem.loadDefaultMenuItems()) {
					textArea.setText("Default menu items are already set.");
				} else {
					textArea.setText("Default menu items loaded successfully.");
				}
			}
		});
		loadMenuBt.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		loadMenuBt.setBounds(32, 154, 149, 29);
		contentPane.add(loadMenuBt);

		JButton displayMenuBt = new JButton("Display Menu");
		displayMenuBt.setBackground(new Color(233, 34, 25));
		displayMenuBt.setForeground(new Color(0, 0, 0));
		displayMenuBt.setFont(new Font("Lucida Grande", Font.PLAIN, 16));
		displayMenuBt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (!FoodOrderSystem.checkMenuItems()) {
					textArea.setText("Please first load menus.");
				} else {
					textArea.setText(FoodOrderSystem.displayMenus());
				}
			}
		});
		displayMenuBt.setBounds(32, 195, 149, 29);
		contentPane.add(displayMenuBt);

		JButton purchaseFoodBt = new JButton("Purchase Food");
		purchaseFoodBt.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				pf.setVisible(true);
				setVisible(false);
			}
		});
		purchaseFoodBt.setBounds(47, 473, 136, 29);
		contentPane.add(purchaseFoodBt);
	}
}