package textfields;

import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;

import javax.swing.JTextField;

/**
 * Kereső mező az autókhoz.
 *
 */
public class CarSearch extends JTextField implements FocusListener {

	private static final long serialVersionUID = -3514896797219121964L;
	
	/**
	 * Placeholder text
	 */
	private String placeholder;
	
	/**
	 * Konstruktor. Létrehozza a JTextFieldet, beállítja a placeholdert
	 * és a focus listenert
	 */
	public CarSearch() {
		super();
		this.placeholder = "Search for car";
		this.setText(placeholder);
		this.addFocusListener(this);
	}
	
	/**
	 * Visszadja a placeholdert
	 * @return
	 */
	public String getPlaceholder() {
		return this.placeholder;
	}
	
	/**
	 * Ha a mező focusban van törli a placeholdert és ""-re állítja.
	 */
	@Override
	public void focusGained(FocusEvent e) {
		if (this.getText().equals(placeholder)) {
			this.setText("");
		}
	}
	
	/**
	 * Ha a mező kikerül a focusból, visszaállítja placeholdert.
	 */
	@Override
	public void focusLost(FocusEvent e) {
		if (this.getText().equals("") | this.getText().equals(placeholder)) {
			this.setText(placeholder);
		}
		
	}
}
