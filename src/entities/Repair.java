package entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Javítás entitás
 *
 */
public class Repair implements Serializable {

	private static final long serialVersionUID = 4445809004151327386L;
	/**
	 * Autó azonosító
	 */
	private String carId;
	/**
	 * Javítás azonosító
	 */
	private String repairId;
	/**
	 * Javítás dátuma
	 */
	private LocalDate date;
	/**
	 * Javítás ára
	 */
	private double price;
	/**
	 * Javítás leírása
	 */
	private String description;
	
	/**
	 * Konstruktor. Létrehot egy javítás példányt.
	 * @param carId
	 * @param date
	 * @param price
	 * @param description
	 */
	public Repair(String carId, LocalDate date, double price, String description) {
		this.carId = carId;
		this.repairId = UUID.randomUUID().toString();
		this.date = date;
		this.price = price;
		this.description = description;
	}
	
	/**
	 * Visszaadja az autó azonosítóját-
	 * @return carId
	 */
	public String getCarId() {
		return this.carId;
	}
	
	/**
	 * Visszaadja a javítás azonosítóját.
	 * @return repairId
	 */
	public String getRepairId() {
		return this.repairId;
	}
	
	/**
	 * Visszaadja a javítás dátumát.
	 * @return date
	 */
	public LocalDate getDate() {
		return this.date;
	}
	
	/**
	 * Beállítja a javítás dátumát
	 * @param date
	 */
	public void setDate(LocalDate date) {
		this.date = date;
	}
	
	/**
	 * Visszaadja a javítás árát.
	 * @return price
	 */
	public double getPrice() {
		return this.price;
	}
	
	/**
	 * Beállítja a javítás árát.
	 * @param price
	 */
	public void setPrice(double price) {
		this.price = price;
	}
	
	/**
	 * Visszaadja a javítás leírását.
	 * @return description
	 */
	public String getDescription() {
		return this.description;
	}
	
	/**
	 * Beállítja a javítás leírását.
	 * @param description
	 */
	public void setDescription(String description) {
		this.description = description;
	}
	
}
