package panels;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import buttons.NewClientButton;
import buttons.RemoveClientButton;
import tables.ClientDataTable;
import textfields.ClientSearch;

/**
 * Ügyfelek panelje. Ezen jelenik meg az ügyfel tábla, gombok, kereső mező.
 *
 */
public class ClientPanel extends JPanel implements DocumentListener, ActionListener {

	private static final long serialVersionUID = -1571483415022189300L;
	/**
	 * Ügyfél hozzáadása gomb.
	 */
	private JButton newClientButton;
	/**
	 * Ügyfél törlése gomb.
	 */
	private JButton removeClientButton;
	/**
	 * Check box edithez.
	 */
	private JCheckBox editableCheckBox;
	/**
	 * Ügyfél kereső mező.
	 */
	private ClientSearch clientSearch;
	/**
	 * JPanel a gomboknak, kereső mezőknek.
	 */
	private JPanel clientComponentPanel;
	/**
	 * JScrollPane az ügyfél táblához.
	 */
	private JScrollPane clientJsp;
	/**
	 * Ügyfél tábla.
	 */
	private ClientDataTable clientDataTable;
	
	/**
	 * Konstruktor. Létrehozza a panel, táblát, stb..
	 * @param repairPanel
	 * @param carPanel
	 */
	public ClientPanel(RepairPanel repairPanel, CarPanel carPanel) {
		super();
		
		this.setLayout(new BorderLayout());
		this.setBorder(BorderFactory.createTitledBorder("Clients"));
		
		
		this.clientDataTable = new ClientDataTable(carPanel, repairPanel);
		
		this.clientJsp = new JScrollPane(clientDataTable);
		this.add(clientJsp,BorderLayout.CENTER);
		
		this.clientComponentPanel = new JPanel();
		clientComponentPanel.setLayout(new BoxLayout(clientComponentPanel, BoxLayout.X_AXIS));
		
		buttonInit();
		searchInit();
		this.editableCheckBox = new JCheckBox("Edit");
		this.editableCheckBox.addActionListener(this);
		clientComponentPanel.add(editableCheckBox);
		
		clientComponentPanel.add(Box.createHorizontalGlue());
		
		this.add(clientComponentPanel, BorderLayout.NORTH);
	}
	
	/**
	 * Inicializálja a gombokat
	 */
	private void buttonInit() {
		this.newClientButton = new NewClientButton(clientDataTable);
		clientComponentPanel.add(newClientButton);
		this.removeClientButton = new RemoveClientButton(clientDataTable);
		clientComponentPanel.add(removeClientButton);
	}
	
	/**
	 * Inicializálja a kereső mezőt.
	 */
	private void searchInit() {
		this.clientSearch = new ClientSearch();
		this.clientSearch.getDocument().addDocumentListener(this);
		clientComponentPanel.add(clientSearch);
	}
	
	/**
	 * Beállítja az ügyfélek tábláját.
	 * @param clientDataTable
	 */
	public void setClientDataTable(ClientDataTable clientDataTable) {
		this.clientDataTable = clientDataTable;
	}

	/**
	 * Document listener a kerséshez.
	 */
	@Override
	public void insertUpdate(DocumentEvent e) {
		if (!clientSearch.getText().equals(clientSearch.getPlaceholderText())) {
			clientDataTable.setRowSorter(clientDataTable.searchForPhoneNumber(clientDataTable.getClientModel().getClientDataList(), clientSearch.getText()));
		}
		
	}
	
	/**
	 * Document listener a kerséshez.
	 */
	@Override
	public void removeUpdate(DocumentEvent e) {
		clientDataTable.setRowSorter(clientDataTable.searchForPhoneNumber(clientDataTable.getClientModel().getClientDataList(), clientSearch.getText()));
	}

	/**
	 * Document listener a kerséshez.
	 */
	@Override
	public void changedUpdate(DocumentEvent e) {
		clientDataTable.setRowSorter(clientDataTable.searchForPhoneNumber(clientDataTable.getClientModel().getClientDataList(), clientSearch.getText()));
	}

	/**
	 * Edit gomb állapotának ellenőrzése. Ha be van jelölve, akkor editelhető a tábla, egyébként nem.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if (editableCheckBox.isSelected()) {
			clientDataTable.getClientModel().setEditable(true);
		}
		else {
			clientDataTable.getClientModel().setEditable(false);
		}
	}
}
