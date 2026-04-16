package panels;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import buttons.NewRepairButton;
import buttons.RemoveRepairButton;
import tables.RepairDataTable;
import textfields.RepairSearch;

/**
 * Javítások panellje. Ezen jelenik meg az javítás tábla, gombok, kereső mező.
 * @author peterbrezovcsik
 *
 */
public class RepairPanel extends JPanel implements DocumentListener, ActionListener {

	private static final long serialVersionUID = -2559746442711828424L;
	
	/**
	 * Javítás hozzáadása gomb.
	 */
	private NewRepairButton newRepairButton;
	/**
	 * Javítás törlése gomb.
	 */
	private RemoveRepairButton removeRepairButton;
	/**
	 * Javítás tábla
	 */
	private RepairDataTable repairDataTable;
	/**
	 * Javítás kereső mező
	 */
	private RepairSearch repairSearch;
	/**
	 * JPanel a gomboknak, kereső mezőnek 
	 */
	private JPanel repairComponentPanel;
	/**
	 * JScrollPane a javítás táblának
	 */
	private JScrollPane repairJsp;
	/**
	 * Check box edithez
	 */
	private JCheckBox editableCheckBox;
	
	/**
	 * Konstruktor. Létrehozza a panel, táblát, stb..
	 * @param
	 */
	public RepairPanel() {
		super();
		this.setLayout(new BorderLayout());
		this.setBorder(BorderFactory.createTitledBorder("Repairs"));
		
		this.repairDataTable = new RepairDataTable();
		this.repairJsp = new JScrollPane(repairDataTable);
		this.add(repairJsp, BorderLayout.CENTER);
		
		this.repairComponentPanel = new JPanel();
		repairComponentPanel.setLayout(new BoxLayout(repairComponentPanel, BoxLayout.X_AXIS));
		
		buttonInit();
		searchInit();
		
		this.editableCheckBox = new JCheckBox("Edit");
		this.editableCheckBox.addActionListener(this);
		repairComponentPanel.add(editableCheckBox);

		this.add(repairComponentPanel, BorderLayout.NORTH);
	}
	
	/**
	 * Gombokat inicializálja.
	 */
	private void buttonInit() {
		this.newRepairButton = new NewRepairButton(repairDataTable);
		repairComponentPanel.add(newRepairButton);
		this.removeRepairButton = new RemoveRepairButton(repairDataTable);
		repairComponentPanel.add(removeRepairButton);
	}
	
	/**
	 * Keresés mezőt inicializálja.
	 */
	private void searchInit() {
		this.repairSearch = new RepairSearch();
		this.repairSearch.getDocument().addDocumentListener(this);
		repairComponentPanel.add(repairSearch);
	}
	
	/**
	 * Beállítja a javítás táblát, a javítás törlése gomb számára.
	 * @param repairDataTable
	 */
	public void setRepairDataTableForRepairButtons(RepairDataTable repairDataTable) {
		newRepairButton.setRepairDataTable(repairDataTable);
		removeRepairButton.setRepairDataTable(repairDataTable);
	}
	
	/**
	 * Beállítja a javítás táblát.
	 * @param repairDataTable
	 */
	public void setRepairDataTable(RepairDataTable repairDataTable) {
		this.repairDataTable = repairDataTable;
	}
	
	/**
	 * Törli a JScrollPane-t
	 */
	public void removeJspFromPanel() {
		this.remove(repairJsp);
	}
	
	/**
	 * Beállítja a JScrollPane-t
	 * @param repairJsp
	 */
	public void setRepairJsp(JScrollPane repairJsp) {
		this.repairJsp = repairJsp;
		this.add(repairJsp);
		this.revalidate();
		this.repaint();
	}

	/**
	 * Keresés mező document listenere. 
	 */
	@Override
	public void insertUpdate(DocumentEvent e) {
		if (!repairSearch.getText().equals(repairSearch.getPlaceholder())) {
			repairDataTable.setRowSorter(repairDataTable.searchForDescription(repairDataTable.getRepairModel().getRepairList(), repairSearch.getText()));
		}
	}

	/**
	 * Keresés mező document listenere. 
	 */
	@Override
	public void removeUpdate(DocumentEvent e) {
		repairDataTable.setRowSorter(repairDataTable.searchForDescription(repairDataTable.getRepairModel().getRepairList(), repairSearch.getText()));
	}

	/**
	 * Keresés mező document listenere. 
	 */
	@Override
	public void changedUpdate(DocumentEvent e) {
		repairDataTable.setRowSorter(repairDataTable.searchForDescription(repairDataTable.getRepairModel().getRepairList(), repairSearch.getText()));
	}
	
	/**
	 * Edit gomb állapotának ellenőrzése. Ha be van jelölve, akkor editelhető a tábla, egyébként nem.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if (editableCheckBox.isSelected()) {
			repairDataTable.getRepairModel().setEditble(true);
		}
		else {
			repairDataTable.getRepairModel().setEditble(false);
		}
	}
}
