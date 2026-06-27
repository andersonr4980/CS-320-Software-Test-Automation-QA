
import java.util.Date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppointmentServiceTest {
	
	private AppointmentService as;
	private Date future;
	private Date past;

		
	@BeforeEach
	void setup() {
	    	
	  	as = new AppointmentService();
	    long now = System.currentTimeMillis();
	    future = new Date(now + 86400000L);
	    past = new Date(now - 86400000L);

	        
	    }

	@Test
	public void successAddAppointment(){
			
		as.addNewAppointment("1", future, "Testing.");
		
		Appointment temp = as.getAppointment("1");
		
		assertNotNull(temp.getAppointmentId());
		assertNotNull(temp.getAppointmentDate());
		assertNotNull(temp.getAppointmentDescription());
		
		assertEquals("1", temp.getAppointmentId());
		assertEquals(future, temp.getAppointmentDate());
		assertEquals("Testing.", temp.getAppointmentDescription());
	
	}
	
	@Test
	public void failAddAppointmentId() {
		
		assertThrows(IllegalArgumentException.class, () -> {as.addNewAppointment(null, future, "Testing.");});
		assertThrows(IllegalArgumentException.class, () -> {as.addNewAppointment("", future, "Testing.");});
		assertThrows(IllegalArgumentException.class, () -> {as.addNewAppointment("112233445566778899", future, null);});
	}
	
	@Test
	public void failAddAppointmentDate() {

		assertThrows(IllegalArgumentException.class, () -> {as.addNewAppointment("1", past, "Testing.");});
		assertThrows(IllegalArgumentException.class, () -> {as.addNewAppointment("1", null, "Testing.");});
		
	}
	
	@Test
	public void failAddAppointmentDescription() {
		
		assertThrows(IllegalArgumentException.class, () -> {as.addNewAppointment("1", future, null);});
		assertThrows(IllegalArgumentException.class, () -> {as.addNewAppointment("1", future, "Testing.Testing.Testing.Testing.Testing.Testing.Testing.");});
		assertThrows(IllegalArgumentException.class, () -> {as.addNewAppointment("1", future, "");});
	}
	
	@Test
	public void successDeleteAppointment() {
	
		as.addNewAppointment("1", future, "Testing.");
		
		as.deleteAppointment("1");
		
		assertThrows(IllegalArgumentException.class, () -> {as.getAppointment("1");});
	}
	
	@Test
	public void failDeleteAppointment( ) {
		
		as.addNewAppointment("1", future, "Testing.");
		
		assertThrows(IllegalArgumentException.class, () -> {as.deleteAppointment("0");});
		assertThrows(IllegalArgumentException.class, () -> {as.deleteAppointment(null);});
		
		as.deleteAppointment("1");
		
		assertThrows(IllegalArgumentException.class, () -> {as.deleteAppointment("1");});
	}
	
	@Test
	public void successGetAppointment() {
		
		as.addNewAppointment("1", future, "Testing.");
		
		Appointment temp = as.getAppointment("1");
		
		assertNotNull(temp.getAppointmentId());
		assertNotNull(temp.getAppointmentDate());
		assertNotNull(temp.getAppointmentDescription());
		
		assertEquals("1", temp.getAppointmentId());
		assertEquals(future, temp.getAppointmentDate());
		assertEquals("Testing.", temp.getAppointmentDescription());
		
	}
	
	@Test
	public void failGetAppointment() {
		
		as.addNewAppointment("1", future, "Testing.");
		
		
		assertThrows(IllegalArgumentException.class, () -> {as.getAppointment("0");});
		assertThrows(IllegalArgumentException.class, () -> {as.getAppointment(null);});
	}
}
