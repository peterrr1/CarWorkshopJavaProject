package tables;

import java.util.List;

import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.RowSorter;
import javax.swing.table.TableRowSorter;

import datamodels.RepairDataTableModel;
import entities.Repair;

/**
 * A javítások táblája
 *
 */
public class RepairDataTable extends JTable {

	private static final long serialVersionUID = -63210489151620407L;
	
	/**
	 * A jelenleg kiválasztott ügyfél azonosítója.
	 */
	private static String currentClientIndex;
	/**
	 * A jelenleg kiválasztott autó azonosítója.
	 */
	private static String currentCarIndex;
	
	/**
	 * A táblához tartozó model.
	 */
	private RepairDataTableModel repairModel;
	
	/**
	 * Konmstruktor. Létrehozza az alapértelmezett táblát, amiben az
	 * összes javítás megjelenik
	 */
	public RepairDataTable() {
		super();
		this.repairModel = new RepairDataTableModel();
		this.setModel(repairModel);
		this.setAutoCreateRowSorter(true);
	}
	
	/**
	 * Konstruktor. Létrehoz egy olyan táblát amiben csak a megadott autónak a javításai vannak.
	 * @param clientIndex
	 * @param carIndex
	 */
	public RepairDataTable(String clientIndex, String carIndex) {
		super();
		this.repairModel = new RepairDataTableModel(clientIndex, carIndex);
		this.setModel(repairModel);
		
		currentClientIndex = clientIndex;
		currentCarIndex = carIndex;
		
		this.getTableHeader().setReorderingAllowed(false);
		this.setAutoCreateRowSorter(true);
	}
	
	/**
	 * A táblában csak a keresett leírással rendelkező javításokat mutatja.
	 * @param repairList
	 * @param description
	 * @return tableRowSorter
	 */
	public RowSorter<RepairDataTableModel> searchForDescription(List<Repair> repairList, String description) {
		RowFilter<RepairDataTableModel, Integer> rowFilter = new RowFilter<>() {
			@Override
			public boolean include(Entry<? extends RepairDataTableModel, ? extends Integer> entry) {
				return repairList.get(entry.getIdentifier()).getDescription().toLowerCase().contains(description.toLowerCase());
			}
		};
		TableRowSorter<RepairDataTableModel> tableRowSorter = new TableRowSorter<>(repairModel);
		tableRowSorter.setRowFilter(rowFilter);
		return tableRowSorter;
	}
	
	/**
	 * Visszaadja a tábla modeljét.
	 * @return
	 */
	public RepairDataTableModel getRepairModel() {
		return this.repairModel;
	}
	
	/**
	 * Visszaadja a jelenlegi ügyfél azonosítóját.
	 * @return currentClientIndex
	 */
	public String getCurrentClientIndex() {
		return currentClientIndex;
	}
	
	/**
	 * Visszaadja a jelenlegi autó azonosítóját.
	 * @return currentCarIndex
	 */
	public String getCurrentCarIndex() {
		return currentCarIndex;
	}
}
