package buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import tables.RepairDataTable;

/**
 * Javítás törlése gomb.
 */
public class RemoveRepairButton extends JButton implements ActionListener {

	private static final long serialVersionUID = 9129021263500447649L;

	/**
	 * Javítások táblája
	 */
	private RepairDataTable repairDataTable;
	
	/**
	 * Konstruktor. Létrehozza a gombot, beállítja az action listenert
	 * @param carDataTable
	 */
	public RemoveRepairButton(RepairDataTable repairDataTable) {
		super("Remove repair");
		this.repairDataTable = repairDataTable;
		this.addActionListener(this);
	}
	
	/**
	 * Beállítja a javítások táblát.
	 * @param repairDataTable
	 */
	public void setRepairDataTable(RepairDataTable repairDataTable) {
		this.repairDataTable = repairDataTable;
	}
	
	/**
	 * Megnyit egy ablakot emiben megkérdezi, hogy biztos törlésre kerüljön-e a javítás.
	 * Igen esétén törli a javítást a táblából.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if (JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this repair?", "Delete repair", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
			this.repairDataTable.getRepairModel().removeRepair(repairDataTable.getCurrentClientIndex(), repairDataTable.getCurrentCarIndex(),
					repairDataTable.getRepairModel().getValueAt(repairDataTable.getSelectedRow(), 1).toString());
		}
	}
}
