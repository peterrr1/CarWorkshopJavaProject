package buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import tables.ClientDataTable;

/**
 * Ügyfél törlése gomb.
 *
 */
public class RemoveClientButton extends JButton implements ActionListener {

	private static final long serialVersionUID = 941797893168032498L;
	
	/**
	 * Ügyfelek táblája
	 */
	private ClientDataTable clientDataTable;
	
	/**
	 * Konstruktor. Létrehozza a gombot, beállítja az action listenert
	 * @param carDataTable
	 */
	public RemoveClientButton(ClientDataTable clientDataTable) {
		super("Remove client");
		this.clientDataTable = clientDataTable;
		this.addActionListener(this);
	}
	/**
	 * Megnyit egy ablakot emiben megkérdezi, hogy biztos törlésre kerüljön-e az ügyfél.
	 * Igen esétén törli az ügyfelet a táblából.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		int option = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this client?", "Delete client", JOptionPane.YES_NO_OPTION);
		if (option == JOptionPane.YES_OPTION) {
			clientDataTable.getClientModel().removeClient(clientDataTable.getValueAt(clientDataTable.getSelectedRow(), 0).toString());
		}
	}
}
