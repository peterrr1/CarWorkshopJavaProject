package panels;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.text.ParseException;
import java.time.LocalDate;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.text.MaskFormatter;

/**
 * Panel új javítás hozzáadásához.
 *
 */
public class NewRepairPanel extends JPanel {

	private static final long serialVersionUID = 5102886005946049824L;
	
	/**
	 * TextField dátum megadásához.
	 */
	private JFormattedTextField date;
	/**
	 * TextField ár megadásához.
	 */
	private JTextField price;
	/**
	 * TextField leírás megadásához.
	 */
	private JTextField description;
	
	/**
	 * Konstruktor. Létrehozza a panel, beállítja a layoutot,
	 * labeleket, textfieldeket létrehozza.
	 */
	public NewRepairPanel() {
		super();
		this.setLayout(new BorderLayout());
		
		JPanel labelPanel = new JPanel(new GridLayout(0,1));
		labelPanel.add(new JLabel("Date:"));
		labelPanel.add(new JLabel("Price:"));
		labelPanel.add(new JLabel("Description:"));
		this.add(labelPanel, BorderLayout.WEST);
		
		JPanel inputPanel = new JPanel(new GridLayout(0,1));
		this.date = new JFormattedTextField(createFormatter("####-##-##"));
		this.price = new JTextField(15);
		this.description = new JTextField(15);
		inputPanel.add(date);
		inputPanel.add(price);
		inputPanel.add(description);
		this.add(inputPanel, BorderLayout.CENTER);
	}
	
	/**
	 * Dátum textField-hez formatter. yyyy-MM-dd formátumú dátumokat lehet csak beírni
	 * @param s
	 * @return foramtter
	 */
	private MaskFormatter createFormatter(String s) {
		MaskFormatter formatter = null;
		
		try {
			formatter = new MaskFormatter(s);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return formatter;
	} 
	
	/**
	 * Visszaadja a date textField-ben lévő dátumot.
	 * @return firstName
	 */
	public LocalDate getDate() {
		return LocalDate.parse(this.date.getText());
	}
	
	/**
	 * Visszaadja a price textField-ben lévő értéket.
	 * @return firstName
	 */
	public double getPrice() {
		return Double.parseDouble(this.price.getText());
	}
	
	/**
	 * Visszaadja a description textField-ben lévő szöveget.
	 * @return firstName
	 */
	public String getDescription() {
		return this.description.getText();	
	}
}
