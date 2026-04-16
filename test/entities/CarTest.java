package entities;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import exceptions.ExistingLicensePlateException;
import exceptions.ExistingPhoneNumberException;

public class CarTest {

	Car car;
	
	@Before
	public void setUp() {
		try {
			car = new Car("2","AAA-111", "Suzuki", "Swift");
		} catch (ExistingLicensePlateException e) {
			e.printStackTrace();
		}
	}
	
	@Test
	public void testGetClientId() {
		assertEquals("car.getClientId()", "2", car.getClientId());
	}
	@Test
	public void testGetLicensePlate() {
		assertEquals("car.getLicensePlate", "AAA-111", car.getLicensePlate());
	}
	@Test
	public void testGetMake() {
		assertEquals("car.getMake()", "Suzuki", car.getMake());
	}
	@Test
	public void testGetModell() {
		assertEquals("car.getModell()", "Swift", car.getModel());
	}
	@Test
	public void testSetLicensePlate() {
		car.setLicensePlate("ABC-123");
		assertEquals("car.setPhoneNumber()", "ABC-123", car.getLicensePlate());
	}
	@Test
	public void testSetMake() {
		car.setMake("Ford");
		assertEquals("car.setMake()", "Ford", car.getMake());
	}
	@Test
	public void testSetModel() {
		car.setModel("Mondeo");
		assertEquals("car.setModel()", "Mondeo", car.getModel());
	}
	@Test(expected=ExistingLicensePlateException.class)
	public void testConstructorException() throws ExistingLicensePlateException, ExistingPhoneNumberException {
		Client client = new Client("asd", "asd", "asd", "asd");
		Car car2 = new Car(client.getClientId(), "BBB-111", "Ford", "Focus");
		Client.getClientList().add(client);
		Client.getClientList().get(0).getCars().add(car2);
		@SuppressWarnings("unused")
		Car car3 = new Car(client.getClientId(), "BBB-111", "Opel", "Astra");
	}
}
