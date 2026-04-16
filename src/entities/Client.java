package entities;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import exceptions.ExistingPhoneNumberException;

/**
 * Ügyfél entitás
 *
 */
public class Client implements Serializable {

	private static final long serialVersionUID = 7796486333667259748L;

	/**
	 * Statikus lista, az összes ügyfél objektum ebbe kerül.
	 */
	private static List<Client> clientList = new ArrayList<Client>();
	
	/**
	 * Azonosító
	 */
	private String clientId;
	/**
	 * Kersztnév
	 */
	private String firstName;
	/**
	 * Vezetéknév
	 */
	private String lastName;
	/**
	 * Telefonszám
	 */
	private String phoneNumber;
	/**
	 * Email cím
	 */
	private String email;
	
	/**
	 * Az ügyfélhez tartozó autók listája.
	 */
	private List<Car> clientCars;
	
	/**
	 * Konstruktor. Létrehoz egy ügyfél példányt.
	 * @param firstName
	 * @param lastName
	 * @param phoneNumber
	 * @param email
	 * @throws ExistingPhoneNumberException
	 */
	public Client(String firstName, String lastName, String phoneNumber, String email) throws ExistingPhoneNumberException {
		checkPhoneNumber(phoneNumber);
		
		this.clientId = UUID.randomUUID().toString();
		this.firstName = firstName;
		this.lastName = lastName;
		this.phoneNumber = phoneNumber;
		this.email = email;
		this.clientCars = new ArrayList<Car>();
	}
	
	/**
	 * Ellenőrzi, hogy létezik-e a megadott telefonszámmal ügyfél. ha létezik exception-t dob.
	 * @param phoneNumber
	 * @throws ExistingPhoneNumberException
	 */
	private void checkPhoneNumber(String phoneNumber) throws ExistingPhoneNumberException  {
		for (int i = 0; i < clientList.size(); i++) {
			if (clientList.get(i).getPhoneNumber().equals(phoneNumber)) {
				throw new ExistingPhoneNumberException("Phone number already exists: " + phoneNumber);
			}
		}
	}
	
	/**
	 * Visszaadja az ügyfélhez tartozó autók listáját.
	 * @return List<Car> clientCars
	 */
	public List<Car> getCars() {
		return this.clientCars;
	}
	/**
	 * Visszaadja az összes ügyfelet tartalmazó listát.
	 * @return List<Client> clientList
	 */
	public static List<Client> getClientList() {
		return clientList;
	}
	
	/**
	 * Visszaadja az ügyfél azonosítóját.
	 * @return clientId
	 */
	public String getClientId() {
		return this.clientId;
	}
	
	/**
	 * Visszaadja az ügyfél keresztnevét.
	 * @return firstName
	 */
	public String getFirstName() {
		return this.firstName;
	}
	
	/**
	 * Beállítja az ügyfél keresztnevét.
	 * @param firstName
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	/**
	 * Visszaadja az ügyfél vezetéknevét.
	 * @return lastName
	 */
	public String getLastName() {
		return this.lastName;
	}
	
	/**
	 * Beállítja az ügyfél vezetéknevét
	 * @param lastName
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	/**
	 * Visszaadja az ügyfél telefonszámát.
	 * @return phoneNumber
	 */
	public String getPhoneNumber() {
		return this.phoneNumber;
	}
	
	/**
	 * Beállítja az ügyfél telefonszámát és ellenőrzi, hogy létezik-e már.
	 * @param phoneNumber
	 */
	public void setPhoneNumber(String phoneNumber) throws ExistingPhoneNumberException {
		checkPhoneNumber(phoneNumber);
		this.phoneNumber = phoneNumber;
	}
	
	/**
	 * Visszaadja az ügyfél email címét
	 * @return email 
	 */
	public String getEmail() {
		return this.email;
	}
	
	/**
	 * Beállítja az ügyfél email címét.
	 * @param email
	 */
	public void setEmail(String email) {
		this.email = email;
	}
}
