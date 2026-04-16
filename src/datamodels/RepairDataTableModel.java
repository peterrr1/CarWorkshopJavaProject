package datamodels;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import entities.Client;
import entities.Repair;

/**
 * 
 * A javítások táblájának a modelje
 *
 */
public class RepairDataTableModel extends AbstractTableModel {

	private static final long serialVersionUID = 4892741926533568457L;

	/**
	 * Javításokat tartalmazó lista
	 */
	private List<Repair> data = new ArrayList<Repair>();
	
	/**
	 * Oszlopok neveit tartalmazó tömb.
	 */
	private String columnNames[] = {"CarID", "RepairID", "Date", "Price", "Description"};
	/**
	 * Az oszlopokban szereplő adatok típusát határozza meg.
	 */
	private Class<?> columnClass[] = {
			String.class, String.class, LocalDate.class, Double.class, String.class
	};
	/**
	 * Az oszlopok szerkeszthetőségét jelöli. Ha igaz, akkor szerkeszthetők, ha hamis akkor nem.
	 */
	private boolean editable;
	
	/**
	 * Alapértelmezett model konstruktora. Az összes javítás adatát betölti a tábla adatai közé.
	 *
	 */
	public RepairDataTableModel() {
		for (int i = 0; i < Client.getClientList().size(); i++) {
			for (int j = 0; j < Client.getClientList().get(i).getCars().size(); j++) {
				for (int k = 0; k < Client.getClientList().get(i).getCars().get(j).getRepairs().size(); k++) {
					data.add(Client.getClientList().get(i).getCars().get(j).getRepairs().get(k));
				}
			}
		}
	}
	
	/**
	 * Az adott autó adatait betölti a listába
	 * 
	 * @param clientId Az ügyfél azonosítója
	 * @param carId Az autó azonosítója
	 */
	public RepairDataTableModel(String clientId, String carId) {
		for (int i = 0; i < Client.getClientList().size(); i++) {
			if (Client.getClientList().get(i).getClientId().equals(clientId)) {
				for (int j = 0; j < Client.getClientList().get(i).getCars().size(); j++) {
					if (Client.getClientList().get(i).getCars().get(j).getCarId().equals(carId)) {
						for (int k = 0; k < Client.getClientList().get(i).getCars().get(j).getRepairs().size(); k++) {
							data.add(Client.getClientList().get(i).getCars().get(j).getRepairs().get(k));
						}
					}
				}
			}
		}
	}
	
	/**
	 * Beállítja, hogy szerkeszthető-e a tábla.
	 * 
	 * @param editable 
	 */
	public void setEditble(boolean editable) {
		this.editable = editable;
	}
	
	/**
	 * Visszaadja a táblázat sorainak a számát.
	 *
	 * @return int  A táblázat sorainak a száma.
	 */
	@Override
	public int getRowCount() {
		return data.size();
	}
	
	/**
	 * Visszaadja a táblázat oszlopainak a számát.
	 * 
	 * @return int A táblázat oszlopainak a száma.
	 */
	@Override
	public int getColumnCount() {
		return columnNames.length;
	}
	
	/**
	 * Visszaadja a táblázat oszlopainak a típusát.
	 * 
	 * @return Clas<?> A táblázat oszlopainak típusa.
	 */
	@Override
	public Class<?> getColumnClass(int columnIndex) {
		return columnClass[columnIndex];
	}
	
	/**
	 * Visszaadja ,hogy mely oszlopok szerkeszthetők.
	 * 
	 * @return boolean Szerkeszthető-e vagy sem.
	 */
	@Override
	public boolean isCellEditable(int rowIndex, int columnIndex)  {
		if (editable) {
			if (columnIndex > 1) {
				return true;
			}
			return false;	
		}
		return false;
	}
	
	/**
	 * Beállítja, a táblázat adott cellájának az értékét.
	 * 
	 * @param aValue Beálíítandó érték.
	 * @param rowIndex Sorindex
	 * @param columnIndex Oszlopindex
	 */
	@Override
	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
		Repair repair = this.data.get(rowIndex);
		if (columnIndex == 2) {
			repair.setDate((LocalDate) aValue);
		}
		else if (columnIndex == 3) {
			repair.setPrice((Double) aValue);
		}
		else if (columnIndex == 4) {
			repair.setDescription((String) aValue);
		}
	}

	/**
	 * Visszaadja az adott cellában lévő értéket.
	 * 
	 * @param rowIndex Sorindex
	 * @param columnIndex oszlopindex
	 * 
	 * @return String Az adott cella értéke.
	 */
	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		Repair repair = data.get(rowIndex);
		switch (columnIndex) {
			case 0: return repair.getCarId();
			case 1: return repair.getRepairId();
			case 2: return repair.getDate();
			case 3: return repair.getPrice();
			default: return repair.getDescription();
		}
	}
	
	/**
	 * Visszaadja az adott oszlop nevét.
	 * 
	 * @param column Oszlopindex
	 * 
	 * @return String Oszlop neve.
	 */
	@Override
	public String getColumnName(int column) {
		switch (column) {
			case 0: return columnNames[0];
			case 1: return columnNames[1];
			case 2: return columnNames[2];
			case 3: return columnNames[3];
			default: return columnNames[4];
		}
	}
	
	/**
	 * A táblában szereplő javításokat adja vissza.
	 * 
	 * @return List<Repair> Javítások listája
	 */
	public List<Repair> getRepairList() {
		return this.data;
	}
	
	/**
	 * Javítás hozzáadása a táblához. Hozzáadás után frissíti a táblát.
	 * 
	 * @param repair Hozzáadandó javítás
	 * @param clientId Autó tulajdonosának az azonosítója.
	 * @param carId Autó azonosítója
	 */
	public void addRepair(Repair repair, String clientId, String carId) {
		this.data.add(repair);
		for (int i = 0; i < Client.getClientList().size(); i++) {
			if (Client.getClientList().get(i).getClientId().equals(clientId)) {
				for (int j = 0; j < Client.getClientList().get(i).getCars().size(); j++) {
					if (Client.getClientList().get(i).getCars().get(j).getCarId().equals(carId)) {
						Client.getClientList().get(i).getCars().get(j).getRepairs().add(repair);
					}
				}
			}
		}
		fireTableDataChanged();
	}
	
	/**
	 *  Javítás törlése a táblából. Törlés után frissíti a táblát.
	 *  
	 *  @param clientIndex Az autó tulajdonosának az azonosítója.
	 *  @param carIndex Az autó azonosítója.
	 *  @param repairIndex Javytás azonosítója
	 */
	public void removeRepair(String clientIndex, String carIndex, String repairIndex) {
		for (int i = 0; i < Client.getClientList().size(); i++) {
			if (Client.getClientList().get(i).getClientId().equals(clientIndex)) {
				for (int j = 0; j < Client.getClientList().get(i).getCars().size(); j++) {
					if (Client.getClientList().get(i).getCars().get(j).getCarId().equals(carIndex)) {
						for (int k = 0; k < Client.getClientList().get(i).getCars().get(j).getRepairs().size(); k++) {
							if (Client.getClientList().get(i).getCars().get(j).getRepairs().get(k).getRepairId().equals(repairIndex)) {
								data.remove(Client.getClientList().get(i).getCars().get(j).getRepairs().get(k));
								Client.getClientList().get(i).getCars().get(j).getRepairs().remove(k);
							}
						}
					}
				}
			}
		}
		fireTableDataChanged();
	}
}
