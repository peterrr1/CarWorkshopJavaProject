package buttons;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import entities.Car;
import exceptions.ExistingLicensePlateException;
import panels.NewCarPanel;
import tables.CarDataTable;

/**
 * Új autó hozzáadása gomb
 *
 */
public class NewCarButton extends JButton implements ActionListener {

	private static final long serialVersionUID = 1505480896528651374L;
	
	/**
	 * Autók táblája
	 */
	private CarDataTable carDataTable;
	
	/**
	 * Konstruktor. Létrehozza a gombot, beállítja az action listenert
	 * @param carDataTable
	 */
	public NewCarButton(CarDataTable carDataTable) {
		super("New car");
		this.carDataTable = carDataTable;
		this.addActionListener(this);
	}

	/**
	 * Megnyit egy ablakot ahol meg lehet adni az autó adatait.
	 * Ezután példányosít egy autót és a carDataTable-n keresztül meghivja a carDataTableModel
	 * addCar metódusát amivel hozzáadja az autót.
	 */
	@Override
	public void actionPerformed(ActionEvent e) {
		NewCarPanel newCarPanel = new NewCarPanel();
		if (JOptionPane.showConfirmDialog(null, newCarPanel, "Add new car", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
			try {
				Car car = new Car(carDataTable.getCurrentClientIndex(), newCarPanel.getLicensePlate(), newCarPanel.getMake(), newCarPanel.getModel());
				carDataTable.getCarModel().addCar(car, carDataTable.getCurrentClientIndex());
			} catch (ExistingLicensePlateException e1) {
				JOptionPane.showMessageDialog(null, e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
			}
		}
	}
}
