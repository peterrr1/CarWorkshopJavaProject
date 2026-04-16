package datamodels;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import entities.Car;
import entities.Client;

/**
 * 
 * Az autó tábla modelje
 *
 */

public class CarDataTableModel extends AbstractTableModel {

	private static final long serialVersionUID = 7706558133610881715L;
	
	/**
	 * Az autókat tartalmazó lista.
	 */

	private List<Car> data = new ArrayList<Car>();
	
	/**
	 * Oszlopok nevét tartalmazó tömb.
	 */
	private String columnNames[] = {"ClientID", "CarID", "License plate", "Make", "Modell"};
	
	/**
	 * Az oszlopokban szereplő adatok típusát határozza meg.
	 */
	private Class<?> columnClass[] = {
			String.class, String.class, String.class, String.class, String.class
	};
	
	/**
	 * Az oszlopok szerkeszthetőségét jelöli. Ha igaz, akkor szerkeszthetők, ha hamis akkor nem.
	 */
	private boolean editable;
	
	/**
	 * Alapértelmezett model konstruktora. Az összes autó adatát betölti a tábla adatai közé.
	 *
	 */
	public CarDataTableModel() {
		for (int i = 0; i < Client.getClientList().size(); i++) {
			for (int j = 0; j < Client.getClientList().get(i).getCars().size(); j++) {
				data.add(Client.getClientList().get(i).getCars().get(j));
			}
		}
	}

	/**
	 * Az adott ügyfél autóit betölti a tábla adatai közé.
	 * 
	 * @param clientId Az ügyfél id-je
	 */
	public CarDataTableModel(String clientId) {	
		for (int i = 0; i < Client.getClientList().size(); i++) {
			if (Client.getClientList().get(i).getClientId().equals(clientId)) {
				for (int j = 0; j < Client.getClientList().get(i).getCars().size(); j++) {
					data.add(Client.getClientList().get(i).getCars().get(j));
				}
			}
		}
	}
	
	/**
	 * Beállítja, hogy szerkeszthető-e a tábla.
	 * 
	 * @param editable 
	 */
	public void setEditable(boolean editable) {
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
	public boolean isCellEditable(int rowIndex, int columnIndex) {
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
		Car client = this.data.get(rowIndex);
		if (columnIndex == 2) {
			client.setLicensePlate((String) aValue);
		}
		else if (columnIndex == 3) {
			client.setMake((String) aValue);
		}
		else if(columnIndex == 4) {
			client.setModel((String) aValue);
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
		Car car = data.get(rowIndex);
		switch (columnIndex) {
			case 0: return car.getClientId();
			case 1: return car.getCarId();
			case 2: return car.getLicensePlate();
			case 3: return car.getMake();
			default: return car.getModel();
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
	 * A táblában szereplő autókat adja vissza.
	 * 
	 * @return List<Car> Autók listája
	 */
	
	public List<Car> getListOfCars() {
		return data;
	}
	
	/**
	 * Autó hozzáadása a táblához. Hozzáadás után frissíti a táblát.
	 * 
	 * @param car Hozzáadandó autó
	 * @param clientId Autó tulajdonosának az azonosítója.
	 */
	public void addCar(Car car, String clientId) {
		data.add(car);
		for (int i = 0; i < Client.getClientList().size(); i++) {
			if (Client.getClientList().get(i).getClientId().equals(clientId)) {
				Client.getClientList().get(i).getCars().add(car);
			}
		}
		fireTableDataChanged();
	}
	
	/**
	 *  Autó törlése a táblából. Törlés után frissíti a táblát.
	 *  
	 *  @param clientIndex Az autó tulajdonosának az azonosítója.
	 *  @param carIndex Az autó azonosítója.
	 */
	public void removeCar(String clientIndex, String carIndex) {
		for (int i = 0; i < Client.getClientList().size(); i++) {
			if (Client.getClientList().get(i).getClientId().equals(clientIndex)) {
				for (int j = 0; j < Client.getClientList().get(i).getCars().size(); j++) {
					if (Client.getClientList().get(i).getCars().get(j).getCarId().equals(carIndex)) {
						data.remove(Client.getClientList().get(i).getCars().get(j));
						Client.getClientList().get(i).getCars().remove(j);
					}
				}
			}
		}
		fireTableDataChanged();
	}
}
