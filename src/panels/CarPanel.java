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
import buttons.NewCarButton;
import buttons.RemoveCarButton;
import tables.CarDataTable;
import textfields.CarSearch;

/**
 * Autók panellje. Ezen jelenik meg az autó tábla, gombok, kereső mező.
 * @author peterbrezovcsik
 *
 */
public class CarPanel extends JPanel implements DocumentListener, ActionListener {

	private static final long serialVersionUID = -1099079680593978817L;
	/**
	 * Autó hozzáadása gomb
	 */
	private NewCarButton newCarButton;
	/**
	 * Autó törlése gomb.
	 */
	private RemoveCarButton removeCarButton;
	/**
	 * Autó tábla
	 */
	private CarDataTable carDataTable;
	/**
	 * Kereső mező
	 */
	private CarSearch carSearch;
	/**
	 * Gombok, kereső mezők panellje
	 */
	private JPanel carComponentPanel;	
	/**
	 * JScrollPane az autó táblához
	 */
	private JScrollPane carJsp;
	/**
	 * Check box edithez
	 */
	private JCheckBox editableCheckBox;
	
	/**
	 * Konstruktor. Létrehozza a panel, táblát, stb..
	 * @param repairPanel
	 */
	public CarPanel(RepairPanel repairPanel) {
		super();
		
		this.setLayout(new BorderLayout());
		this.setBorder(BorderFactory.createTitledBorder("Cars"));
		
		this.carDataTable = new CarDataTable(repairPanel);
		
		this.carJsp = new JScrollPane(carDataTable);
		this.add(carJsp, BorderLayout.CENTER);
		
		this.carComponentPanel = new JPanel();
		carComponentPanel.setLayout(new BoxLayout(carComponentPanel, BoxLayout.X_AXIS));
		
		
		buttonInit();
		searchInit();
		
		this.editableCheckBox = new JCheckBox("Edit");
		this.editableCheckBox.addActionListener(this);
		carComponentPanel.add(editableCheckBox);
		
		this.add(carComponentPanel, BorderLayout.NORTH);
	}
	
	/**
	 * Gombokat inicializálja.
	 */
	private void buttonInit() {
		this.newCarButton = new NewCarButton(carDataTable);
		carComponentPanel.add(newCarButton);
		this.removeCarButton = new RemoveCarButton(carDataTable);
		carComponentPanel.add(removeCarButton);
	}
	
	/**
	 * Keresés mezőt inicializálja.
	 */
	private void searchInit() {
		this.carSearch = new CarSearch();
		this.carSearch.getDocument().addDocumentListener(this);
		carComponentPanel.add(carSearch);
	}
	
	/**
	 * Visszadja a törlés gombot.
	 * @return removeCarButton
	 */
	public RemoveCarButton getRemoveCarButton() {
		return this.removeCarButton;
	}
	
	/**
	 * Visszaadja az autók tábláját.
	 * @return carDataTable
	 */
	public CarDataTable getCarDataTable() {
		return this.carDataTable;
	}
	
	/**
	 * Beállítja az autók tábláját
	 * @param carDataTable
	 */
	public void setCarDataTable(CarDataTable carDataTable) {
		this.carDataTable = carDataTable;
	}
	
	/**
	 * Törli panelen lévő jscrollpane-t
	 */
	public void removeJspFromPanel() {
		this.remove(carJsp);
	}
	
	/**
	 * Beállítja a penelen lévő jscrollpane-t
	 * @param carJsp
	 */
	public void setCarJsp(JScrollPane carJsp) {
		this.carJsp = carJsp;
		this.add(carJsp);
		this.revalidate();
		this.repaint();
	}
	
	/**
	 * Keresés mező document listenere. 
	 */
	@Override
	public void insertUpdate(DocumentEvent e) {
		if (!carSearch.getText().equals(carSearch.getPlaceholder())) {
			carDataTable.setRowSorter(carDataTable.searchForLicensePlate(carDataTable.getCarModel().getListOfCars(), carSearch.getText()));
		}
	}
	/**
	 * Keresés mező document listenere. 
	 */
	@Override
	public void removeUpdate(DocumentEvent e) {
		carDataTable.setRowSorter(carDataTable.searchForLicensePlate(carDataTable.getCarModel().getListOfCars(), carSearch.getText()));
	}
	/**
	 * Keresés mező document listenere. 
	 */
	@Override
	public void changedUpdate(DocumentEvent e) {
		carDataTable.setRowSorter(carDataTable.searchForLicensePlate(carDataTable.getCarModel().getListOfCars(), carSearch.getText()));	
	}
	
	/**
	 * Edit gomb állapotának ellenőrzése. Ha be van jelölve, akkor editelhető a tábla, egyébként nem.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if (editableCheckBox.isSelected()) {
			carDataTable.getCarModel().setEditable(true);
		}
		else {
			carDataTable.getCarModel().setEditable(false);
		}
	}
}
