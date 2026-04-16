package buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import tables.CarDataTable;

/**
 * Autó törlése gomb.
 *
 */
public class RemoveCarButton extends JButton implements ActionListener {

	private static final long serialVersionUID = 4452794338026019458L;
	
	/**
	 * Autók táblája
	 */
	private CarDataTable carDataTable;
	
	/**
	 * Konstruktor. Létrehozza a gombot, beállítja az action listenert
	 * @param carDataTable
	 */
	public RemoveCarButton(CarDataTable carDataTable) {
		super("Remove car");
		this.addActionListener(this);
		this.carDataTable = carDataTable;
	}

	/**
	 * Beállítja az autók tábláját.
	 * @param carDataTable
	 */
	public void setCarDataTable(CarDataTable carDataTable) {
		this.carDataTable = carDataTable;
	}
	
	/**
	 * Megnyit egy ablakot emiben megkérdezi, hogy biztos törlésre kerüljön-e az autó.
	 * Igen esétén törli az autót a táblából.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		if (JOptionPane.showConfirmDialog(null, "Are you sure you want to delete this car?", "Delete car", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
			carDataTable.getCarModel().removeCar(carDataTable.getCurrentClientIndex(), carDataTable.getCarModel().getValueAt(carDataTable.getSelectedRow(), 1).toString());
		}	
	}
}
