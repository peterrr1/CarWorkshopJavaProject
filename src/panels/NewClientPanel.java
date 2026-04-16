package panels;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Panel új ügyfél hozzáadásához.
 *
 */
public class NewClientPanel extends JPanel {

	private static final long serialVersionUID = -6748044381519028268L;
	
	/**
	 * TextField keresztnév megadásához.
	 */
	private JTextField firstName;
	/**
	 * TextField vezetéknév megadásához.
	 */
	private JTextField lastName;
	/**
	 * TextField telefonszám megadásához.
	 */
	private JTextField phone;
	/**
	 * TextField email megadásához.
	 */
	private JTextField email;
	
	/**
	 * Konstruktor. Létrehozza a panel, beállítja a layoutot,
	 * labeleket, textfieldeket létrehozza.
	 */
	public NewClientPanel() {
		super();
		this.setLayout(new BorderLayout());
		JPanel labelPanel = new JPanel(new GridLayout(0,1));
		labelPanel.add(new JLabel("First name:"));
		labelPanel.add(new JLabel("Last name:"));
		labelPanel.add(new JLabel("Phone number:"));
		labelPanel.add(new JLabel("Email:"));
		this.add(labelPanel, BorderLayout.WEST);
		
		JPanel inputPanel = new JPanel(new GridLayout(0,1));
		this.firstName = new JTextField(15);
		this.lastName = new JTextField(15);
		this.phone = new JTextField(15);
		this.email = new JTextField(15);
		inputPanel.add(firstName);
		inputPanel.add(lastName);
		inputPanel.add(phone);
		inputPanel.add(email);
		this.add(inputPanel, BorderLayout.CENTER);
		
	}
	
	/**
	 * Visszaadja a firstName textField-ben lévő szöveget.
	 * @return firstName
	 */
	public String getFirstName() {
		return this.firstName.getText();
	}
	
	/**
	 * Visszaadja a lastName textField-ben lévő szöveget.
	 * @return lastName
	 */
	public String getLastName() {
		return this.lastName.getText();
	}
	
	/**
	 * Visszaadja a phone textField-ben lévő szöveget.
	 * @return phoneNumber
	 */
	public String getPhoneNumber() {
		return this.phone.getText();
	}
	
	/**
	 * Visszaadja a email textField-ben lévő szöveget.
	 * @return email
	 */
	public String getEmail() {
		return this.email.getText();
	}
}
