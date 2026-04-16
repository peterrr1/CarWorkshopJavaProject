package buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import entities.Client;
import exceptions.ExistingPhoneNumberException;
import panels.NewClientPanel;
import tables.ClientDataTable;

/**
 * Új ügyfél hozzáadása gomb.
 *
 */
public class NewClientButton extends JButton implements ActionListener {

	private static final long serialVersionUID = 2324609154469204175L;
	
	/**
	 * Ügyfelek táblája
	 */
	private ClientDataTable clientDataTable;
	
	/**
	 * Konstruktor. Létrehozza a gombot, beállítja az action listenert
	 * @param carDataTable
	 */
	public NewClientButton(ClientDataTable clientDataTable) {
		super("New client");
		this.clientDataTable = clientDataTable;
		this.addActionListener(this);
	}

	/**
	 * Megnyit egy ablakot ahol meg lehet adni az ügyfél adatait.
	 * Ezután példányosít egy ügyfelet és a clientDataTable-n keresztül meghivja a clientDataTableModel
	 * addClient metódusát amivel hozzáadja az ügyfelet.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		NewClientPanel newClientPanel = new NewClientPanel();
		if (JOptionPane.showConfirmDialog(null, newClientPanel, "Add new client", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
			try {
				Client client = new Client(newClientPanel.getFirstName(), newClientPanel.getLastName(), newClientPanel.getPhoneNumber(), newClientPanel.getEmail());
				this.clientDataTable.getClientModel().addClient(client);
			} catch (ExistingPhoneNumberException e1) {
				JOptionPane.showMessageDialog(null, e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
}
