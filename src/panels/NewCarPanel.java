package panels;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Panel új autó hozzáadásához.
 * 
 */
public class NewCarPanel extends JPanel {

	private static final long serialVersionUID = -6530563591768175896L;
	/**
	 * TextField rendszám megadásához.
	 */
	private JTextField licensePlate;
	/**
	 * TextField márka megadásához.
	 */
	private JTextField make;
	/**
	 * TextField model megadásához.
	 */
	private JTextField model;
	
	
	/**
	 * Konstruktor. Létrehozza a táblát, layoutot,
	 * labeleket, textFieldeket.
	 */
	public NewCarPanel() {
		super();
		this.setLayout(new BorderLayout());
		JPanel labelPanel = new JPanel(new GridLayout(0,1));
		labelPanel.add(new JLabel("License plate:"));
		labelPanel.add(new JLabel("Make:"));
		labelPanel.add(new JLabel("Model:"));
		this.add(labelPanel, BorderLayout.WEST);
		
		this.licensePlate = new JTextField(15);
		this.make = new JTextField(15);
		this.model = new JTextField(15);
		JPanel inputPanel = new JPanel(new GridLayout(0,1));
		inputPanel.add(licensePlate);
		inputPanel.add(make);
		inputPanel.add(model);
		this.add(inputPanel, BorderLayout.CENTER);
	}
	
	/**
	 * Visszaadja a licensePlate textField-ben lévő szöveget.
	 * @return licensePlate
	 */
	public String getLicensePlate() {
		return this.licensePlate.getText();
	}
	
	/**
	 * Visszaadja a make textField-ben lévő szöveget.
	 * @return make
	 */
	public String getMake() {
		return this.make.getText();
	}
	
	/**
	 * Visszaadja a model textField-ben lévő szöveget.
	 * @return model
	 */
	public String getModel() {
		return this.model.getText();
	}
}
