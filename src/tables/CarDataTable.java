package tables;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.RowSorter;
import javax.swing.table.TableRowSorter;

import datamodels.CarDataTableModel;
import entities.Car;
import panels.RepairPanel;

/**
 * Autók JTable-je.
 *
 */

public class CarDataTable extends JTable implements MouseListener {

	private static final long serialVersionUID = 481653455504446828L;
	
	/**
	 * Repair panel-t ezen kersztül lehet elérni.
	 */
	private RepairPanel repairPanel;
	/**
	 * Táblához tartozó tábla model
	 */
	private CarDataTableModel carDataTableModel;
	/**
	 * A jelenleg kiválasztott ügyfél azonosítója.
	 * Az adott azonosítójú ügyfél autó jelennek meg.
	 */
	private static String currentClientIndex;
	
	/**
	 * Konstruktor. Létrehozza az alapértelmezett táblát, amiben
	 * minden autó megjelenik.
	 * @param repairPanel
	 */
	public CarDataTable(RepairPanel repairPanel) {
		super();
		
		this.carDataTableModel = new CarDataTableModel();
		this.setModel(carDataTableModel);
		
		this.repairPanel = repairPanel;
		this.getTableHeader().setReorderingAllowed(false);
		this.setAutoCreateRowSorter(true);
		this.addMouseListener(this);
	}
	
	/**
	 * Konstruktor. Létrehoz egy olyan táblát, amiben csak a 
	 * praméterül kapott ügyfél adatai jelennek meg.
	 * @param repairPanel
	 * @param clientIndex
	 */
	public CarDataTable(RepairPanel repairPanel, String clientIndex) {
		super();
		
		this.carDataTableModel = new CarDataTableModel(clientIndex);
		this.setModel(carDataTableModel);
		
		currentClientIndex = clientIndex;
		this.repairPanel = repairPanel;
		this.getTableHeader().setReorderingAllowed(false);
		this.setAutoCreateRowSorter(true);
		this.addMouseListener(this);

	}
	/**
	 * A táblázatban csak a keresett rendszámú autókat mutatja.
	 * @param carList
	 * @param licensePlate
	 * @return tableRowSorter
	 */
	public RowSorter<CarDataTableModel> searchForLicensePlate(List<Car> carList, String licensePlate) {
		RowFilter<CarDataTableModel, Integer> rowFilter = new RowFilter<>() {
			@Override
			public boolean include(Entry<? extends CarDataTableModel, ? extends Integer> entry) {
				return carList.get(entry.getIdentifier()).getLicensePlate().toLowerCase().contains(licensePlate.toLowerCase());
			}
		};
		TableRowSorter<CarDataTableModel> tableRowSorter = new TableRowSorter<>(carDataTableModel);
		tableRowSorter.setRowFilter(rowFilter);
		return tableRowSorter;
	}

	/**
	 * Visszaadja a tábla modeljét.
	 * @return carDataTableModel
	 */
	public CarDataTableModel getCarModel() {
		return this.carDataTableModel;
	}
	
	/**
	 * Visszadja a jelenlegi ügyfél azonosítóját.
	 * @return
	 */
	public String getCurrentClientIndex() {
		return currentClientIndex;
	}
	
	/**
	 * Mouse listener. Ez hozza létre az adott autó javításait tartamazó táblát.
	 * Ha valamelyik sorra kattintés történik, akkor 
	 * a repair panel-ből törli a JScrollPane-t, majd létrehoz egy újat az adott sorban lévő
	 * autó azonosítójával és ezt átadja a repair panelnek. 
	 */
	@Override
	public void mouseClicked(MouseEvent e) {
		repairPanel.removeJspFromPanel();
		RepairDataTable repairDataTable = new RepairDataTable(this.getValueAt(this.getSelectedRow(), 0).toString(), this.getValueAt(this.getSelectedRow(), 1).toString());
		repairPanel.setRepairDataTable(repairDataTable);
		repairPanel.setRepairDataTableForRepairButtons(repairDataTable);
		repairPanel.setRepairJsp(new JScrollPane(repairDataTable));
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
