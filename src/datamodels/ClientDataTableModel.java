package datamodels;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;
import entities.Client;
import exceptions.ExistingPhoneNumberException;

/**
 * 
 * Az ügyfelek táblájának a modelje
 *
 */

public class ClientDataTableModel extends AbstractTableModel {

	private static final long serialVersionUID = -1267602645397591514L;
	
	/**
	 * Ügyfeleket tartalmazó lista.
	 */
	private List<Client> data = new ArrayList<Client>();
	
	/**
	 * Oszlopok nevét tartalmazó tömb.
	 */
	private String columnNames[] = {"ClientID", "First name", "Last name", "Phone", "Email"};
	
	/**
	 * Az oszlopokban szereplő adatok típusát határozza meg.
	 */
	private Class<?> columnClass[] = new Class[] {
			String.class, String.class, String.class, String.class, String.class
	};
	
	/**
	 * Az oszlopok szerkeszthetőségét jelöli. Ha igaz, akkor szerkeszthetők, ha hamis akkor nem.
	 */
	private boolean editable;
	
	/**
	 * Konstruktor. Minden ügyfelet betölt a táblába.
	 */
	public ClientDataTableModel() {
		for (int i = 0; i < Client.getClientList().size(); i++) {
			data.add(Client.getClientList().get(i));
		}
	}

	/**
	 * Visszaadja az ügyfelek listáját.
	 * @return List<Client> Az ügyfelek listája.s
	 */
	public List<Client> getClientDataList() {
		return this.data;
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
	 * Visszaadja az adott cellában lévő értéket.
	 * 
	 * @param rowIndex Sorindex
	 * @param columnIndex oszlopindex
	 * 
	 * @return String Az adott cella értéke.
	 */
	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		Client client = data.get(rowIndex);
		switch (columnIndex) {
			case 0: return client.getClientId();
			case 1: return client.getFirstName();
			case 2: return client.getLastName();
			case 3: return client.getPhoneNumber();
			default: return client.getEmail();
		}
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
    public boolean isCellEditable(int rowIndex, int columnIndex)
    {
		if (editable) {
			if (columnIndex > 0) {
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
		Client client = this.data.get(rowIndex);
		if (columnIndex == 1) {
			client.setFirstName((String) aValue);
		}
		else if (columnIndex == 2) {
			client.setLastName((String) aValue);
		}
		else if (columnIndex == 3) {
			try {
				client.setPhoneNumber((String) aValue);
			} catch (ExistingPhoneNumberException e) {
				JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
		else if (columnIndex == 4 ) {
			client.setEmail((String) aValue);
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
	 * Ügfél hozzáadása a táblához. Hozzáadás után frissíti a táblát.
	 * 
	 * @param client Hozzáadandó ügyfél
	 */
	public void addClient(Client client) {
		this.data.add(client);
		Client.getClientList().add(client);
		fireTableDataChanged();
	}
	
	/**
	 *  Ügyfél törlése a táblából. Törlés után frissíti a táblát.
	 *  
	 *  @param clientIndex Az autó tulajdonosának az azonosítója.
	 *  @param carIndex Az autó azonosítója.
	 */
	public void removeClient(String index) {
		for (int i = 0; i < Client.getClientList().size(); i++) {
			if (Client.getClientList().get(i).getClientId().equals(index)) {
				data.remove(Client.getClientList().get(i));
				Client.getClientList().remove(i);
			}
		}
		fireTableDataChanged();
	}
}
