package entities;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

import exceptions.ExistingPhoneNumberException;

public class ClientTest {

	Client client;
	
	@Before
	public void setUp() {
		try {
			client = new Client("Adam", "Nagy", "06203244543", "adamn@gmail.com");
		} catch (ExistingPhoneNumberException e) {
			e.printStackTrace();
		}
	}
	
	@Test
	public void testGetFirstName() {
		assertEquals("client.getFirstName()", "Adam", client.getFirstName());
	}
	@Test
	public void testGetLastName() {
		assertEquals("client.getLastName()", "Nagy", client.getLastName());
	}
	@Test
	public void testGetPhoneNumber() {
		assertEquals("client.getPhoneNumber()", "06203244543", client.getPhoneNumber());
	}
	@Test
	public void testGetEmail() {
		assertEquals("client.getEmail()", "adamn@gmail.com", client.getEmail());
	}
	@Test
	public void testSetFirstName() {
		client.setFirstName("Peter");
		assertEquals("client.setFirstName()", "Peter", client.getFirstName());
	}
	@Test
	public void testSetLastName() {
		client.setLastName("Toth");
		assertEquals("client.setLastName()", "Toth", client.getLastName());
	}
	@Test
	public void testSetPhoneNumber() {
		try {
			client.setPhoneNumber("06709876543");
		} catch (ExistingPhoneNumberException e) {
			e.printStackTrace();
		}
		assertEquals("client.setPhoneNumber()", "06709876543", client.getPhoneNumber());
	}
	@Test
	public void testSetEmail() {
		client.setEmail("petert@gmail.com");
		assertEquals("client.setEmail()", "petert@gmail.com", client.getEmail());
	}
	@Test(expected=ExistingPhoneNumberException.class)
	public void testConstructorException() throws ExistingPhoneNumberException {
		Client client2 = new Client("Valaki", "Valaki", "06209999999", "email@email.com");
		Client.getClientList().add(client2);
		@SuppressWarnings("unused")	
		Client client3 = new Client("Valaki2", "Valaki2", "06209999999", "email2@email.com");
	}
}
