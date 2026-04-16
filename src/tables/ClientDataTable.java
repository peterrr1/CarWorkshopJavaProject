package tables;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.RowSorter;
import javax.swing.table.TableRowSorter;

import datamodels.ClientDataTableModel;
import entities.Client;
import panels.CarPanel;
import panels.RepairPanel;

/**
 * Az ügyfelek táblája
 *
 */
public class ClientDataTable extends JTable implements MouseListener {

	private static final long serialVersionUID = 3816980511127421725L;
	
	/**
	 * Ezen az attribútumon keresztül éri el a carPanel-t
	 */
	private CarPanel carPanel;
	/**
	 * Ezen az attribútumon keresztül éri el a repairPanel-t.
	 */
	private RepairPanel repairPanel;
	/**
	 * A tábla modelje.
	 */
	private ClientDataTableModel clientModel;
	
	/**
	 * Konstruktor. Létrehoz egy táblát. Beállítja az attribútumokat.
	 * @param carPanel
	 * @param repairPanel
	 */
	public ClientDataTable(CarPanel carPanel, RepairPanel repairPanel) {
		super();
		this.clientModel = new ClientDataTableModel();
		this.setModel(clientModel);
		this.carPanel = carPanel;
		this.repairPanel = repairPanel;
		this.addMouseListener(this);
		this.getTableHeader().setReorderingAllowed(false);
		this.setCellSelectionEnabled(true);
		this.setAutoCreateRowSorter(true);
	}
	
	/**
	 * Visszadja a tábla modeljét.
	 * @return clientModel
	 */
	public ClientDataTableModel getClientModel() {
		return this.clientModel;
	}
	/**
	 * A táblában csak a keresett telfonszámmal rendelkező autókat mutatja.
	 * @param clientList
	 * @param phoneNumber
	 * @return tableRowSorter
	 */
	public RowSorter<ClientDataTableModel> searchForPhoneNumber(List<Client> clientList, String phoneNumber) {
		RowFilter<ClientDataTableModel, Integer> rowFilter = new RowFilter<>() {
			@Override
			public boolean include(Entry<? extends ClientDataTableModel, ? extends Integer> entry) {
				return clientList.get(entry.getIdentifier()).getPhoneNumber().toLowerCase().contains(phoneNumber.toLowerCase());
			}
		};
		TableRowSorter<ClientDataTableModel> tableRowSorter = new TableRowSorter<>(clientModel);
		tableRowSorter.setRowFilter(rowFilter);
		return tableRowSorter;
		
	}
	
	/**
	 * Visszaadaj a carPanel-t
	 * @return carPanel
	 */
	public CarPanel getCarPanel() {
		return this.carPanel;
	}

	/**
	 * Mouse listener. Ez hozza létre az adott ügyfél autóit tartamazó táblát.
	 * Ha valamelyik sorra kattintés történik, akkor 
	 * a car panel-ből törli a JScrollPane-t, majd létrehoz egy újat az adott sorban lévő
	 * ügyfél azonosítójával és ezt átadja a car panelnek. 
	 */
	@Override
	public void mouseClicked(MouseEvent e) {
		carPanel.removeJspFromPanel();
		CarDataTable carDataTable = new CarDataTable(this.repairPanel, clientModel.getValueAt(this.getSelectedRow(), 0).toString());
		carPanel.getRemoveCarButton().setCarDataTable(carDataTable);
		carPanel.setCarDataTable(carDataTable);
		carPanel.setCarJsp(new JScrollPane(carDataTable));
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}
