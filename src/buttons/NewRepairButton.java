package buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import entities.Repair;
import panels.NewRepairPanel;
import tables.RepairDataTable;

/**
 * Új ügyfél hozzáadása gomb.
 *
 */
public class NewRepairButton extends JButton implements ActionListener {

	private static final long serialVersionUID = 1048506482600611423L;

	/**
	 * Javítások táblája
	 */
	private RepairDataTable repairDataTable;
	
	/**
	 * Konstruktor. Létrehozza a gombot, beállítja az action listenert
	 * @param carDataTable
	 */
	public NewRepairButton(RepairDataTable repairDataTable) {
		super("New repair");
		this.repairDataTable = repairDataTable;
		this.addActionListener(this);
	}

	/**
	 * Megnyit egy ablakot ahol meg lehet adni a javítás adatait.
	 * Ezután példányosít egy javítást és a repairDataTable-n keresztül meghivja a repairDataTableModel
	 * addRepair metódusát amivel hozzáadja a javítást.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		NewRepairPanel newRepairPanel = new NewRepairPanel();
		if (JOptionPane.showConfirmDialog(null, newRepairPanel, "Add repair", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
			Repair repair = new Repair(repairDataTable.getCurrentCarIndex(), newRepairPanel.getDate(), newRepairPanel.getPrice(), newRepairPanel.getDescription());
			this.repairDataTable.getRepairModel().addRepair(repair, repairDataTable.getCurrentClientIndex(), repairDataTable.getCurrentCarIndex());
		}
	}
	
	/**
	 * Beállítja a javítás táblát.
	 * @param repairDataTable
	 */
	public void setRepairDataTable(RepairDataTable repairDataTable) {
		this.repairDataTable = repairDataTable;
	}
}
