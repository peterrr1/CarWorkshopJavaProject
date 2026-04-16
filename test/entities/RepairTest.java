package entities;

import static org.junit.Assert.assertEquals;
import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;

public class RepairTest {

	Repair repair;
	
	@Before
	public void setUp() {
		repair = new Repair("10", LocalDate.parse("2022-11-27"), 10000, "Javitas");
	}
	
	@Test
	public void testGetCarId() {
		assertEquals("repair.getCarId()", "10", repair.getCarId());
	}
	@Test
	public void testGetDate() {
		assertEquals("repair.getDate()", LocalDate.parse("2022-11-27"), repair.getDate());
	}
	@Test
	public void testGetPrice() {
		assertEquals("repair.getPrice()", 10000, repair.getPrice(), 2);
	}
	@Test
	public void testGetDescription() {
		assertEquals("repair.getDescription()", "Javitas", repair.getDescription());
	}
	@Test
	public void testSetDate() {
		repair.setDate(LocalDate.parse("2022-01-01"));
		assertEquals("repair.setDate()", LocalDate.parse("2022-01-01"), repair.getDate());
	}
	@Test
	public void testSetPrice() {
		repair.setPrice(7654.12);
		assertEquals("repair.setPrice()", 7654.12, repair.getPrice(), 2);
	}
	@Test
	public void testSetDescription() {
		repair.setDescription("Masik javitas");
		assertEquals("repair.setDescription()", "Masik javitas", repair.getDescription());
	}
}
