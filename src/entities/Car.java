package entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import exceptions.ExistingLicensePlateException;

/**
 * 
 * Autó entitás
 *
 */

public class Car implements Serializable {
	
	private static final long serialVersionUID = 5186450511457785669L;
	
	/**
	 * Tulajdonos azonosító
	 */
	private String clientId;
	/**
	 * Autó azonosító
	 */
	private String carId;
	/**
	 * Rendszám
	 */
	private String licensePlate;
	/**
	 * Márka
	 */
	private String make;
	/**
	 * Típus
	 */
	private String model;
	
	/**
	 * Autóhoz tartozó javítások
	 */
	private List<Repair> carRepairs;
	
	/**
	 * Konstruktor. Létrehoz egy autó objektumot.
	 * @param clientId Tulajdonos azonosítója
	 * @param licensePlate Rendszám
	 * @param make Márka
	 * @param model Típus
	 * @throws ExistingLicensePlateException Exception amit akkor dob, ha a megadott rendszám már létezik.
	 */
	public Car(String clientId, String licensePlate, String make, String model) throws ExistingLicensePlateException {
		checkLicensePlate(licensePlate);
		this.clientId = clientId;
		this.carId = UUID.randomUUID().toString();
		this.licensePlate = licensePlate;
		this.make = make;
		this.model = model;
		this.carRepairs = new ArrayList<Repair>();
		
	}
	/**
	 * Ellenőrzi, hogy a megadott rendszámmal létezik-e már autó.
	 * @param licensePlate Rendszám
	 * @throws ExistingLicensePlateException
	 */
	
	private void checkLicensePlate(String licensePlate) throws ExistingLicensePlateException {
		for (int i = 0; i < Client.getClientList().size(); i++) {
			for (int j = 0; j < Client.getClientList().get(i).getCars().size(); j++) {
				if (Client.getClientList().get(i).getCars().get(j).getLicensePlate().equals(licensePlate)) {
					throw new ExistingLicensePlateException("License plate already exists: " + licensePlate);
				}
			}
		}
	}
	
	/**
	 * Visszaadja a tulajdonos azonosítójat.
	 * @return clientId
	 */
	public String getClientId() {
		return this.clientId;
	}
	
	/**
	 * Visszaadja az autó azonosítóját
	 * @return carId
	 */
	public String getCarId() {
		return this.carId;
	}
	
	/**
	 * Visszaadja az autó rendszámát.
	 * @return licensePlate
	 */
	public String getLicensePlate() {
		return this.licensePlate;
	}
	
	/**
	 * Beállítja az autó rendszámát.
	 * @param licensePlate 
	 */
	public void setLicensePlate(String licensePlate) {
		this.licensePlate = licensePlate;
	}
	
	/**
	 * Visszaadja az autó márkáját.
	 * 
	 * @return make
	 */
	public String getMake() {
		return this.make;
	}
	
	/**
	 * Beállítja az autó márkáját.
	 * @param make 
	 */
	public void setMake(String make) {
		this.make = make;
	}
	
	/**
	 * Visszaadja az autó típusát/modeljét
	 * @return model
	 */
	public String getModel() {
		return this.model;
	}
	
	/**
	 * Beállítja az autó típusát.
	 * @param model
	 */
	public void setModel(String model) {
		this.model = model;
	}
	
	/**
	 * Visszaadja az autóhoz tartozó javítások listáját.
	 * @return List<Repair> carRepairs
	 */
	public List<Repair> getRepairs() {
		return carRepairs;
	}
}
