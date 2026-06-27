

import java.util.Date;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class AppointmentTest {
	
    private Date today;
    private Date future;
    private Date past;
    private Date dayAfter;
	
    @BeforeEach
    void setup() {
        long now = System.currentTimeMillis();
        today = new Date(now);
        future = new Date(now + 86400000L);
        past = new Date(now - 86400000L);
        dayAfter = new Date(now + 172800000L);
        
    }
	
	@Test
	void successAppointmentConstructor() {
		
		Appointment newAppointment = new Appointment("1", future, "Ryan's road test");
		Appointment nextAppointment = new Appointment("2", dayAfter, "Angel's practice test");
		
		assertNotNull(newAppointment.getAppointmentId());
		assertNotNull(nextAppointment.getAppointmentId());

		assertEquals("1", newAppointment.getAppointmentId());
		assertEquals("2", nextAppointment.getAppointmentId());
				
		assertEquals(future, newAppointment.getAppointmentDate());
		assertEquals(dayAfter, nextAppointment.getAppointmentDate());				

		assertEquals("Ryan's road test", newAppointment.getAppointmentDescription());
		assertEquals("Angel's practice test", nextAppointment.getAppointmentDescription());	
	
	}
	
	@Test
	void successSetAppointmentDate() {

	    Appointment appt = new Appointment("1", future, "Valid test");

	    appt.setAppointmentDate(dayAfter);

	    assertEquals(dayAfter, appt.getAppointmentDate());
	}
	
	@Test
	void failConstructorId() throws Exception {
	
		assertThrows(IllegalArgumentException.class, 
				() -> {new Appointment(null, today, "Testing");});
		
		assertThrows(IllegalArgumentException.class, 
				() -> {new Appointment("", today, "Testing");});
		
		assertThrows(IllegalArgumentException.class, 
				() -> {new Appointment("112233445566778899", today, "Testing");});
			
	}

	@Test
	void failConstructorDate() throws Exception {

		assertThrows(IllegalArgumentException.class, 
				() -> {new Appointment("1", null, "Testing");});
		
		assertThrows(IllegalArgumentException.class, 
				() -> {new Appointment("2", past, "Testing");});
			
	}
	
	@Test
	void failConstructorDescription() throws Exception {
		
		assertThrows(IllegalArgumentException.class, 
				() -> {new Appointment("1", today, "");});
		
		assertThrows(IllegalArgumentException.class, 
				() -> {new Appointment("1", today, null);});
		
		assertThrows(IllegalArgumentException.class, 
				() -> {new Appointment("2", today, 
						"111111111122222222223333333333444444444455555555556666666666");});	
	}
	
	@Test
	void failSetDate() throws Exception {
		
		Appointment newAppointment = new Appointment("1", future, "Ryan's road test");
		
		assertThrows(IllegalArgumentException.class, 
				() -> {newAppointment.setAppointmentDate(past);});
	
		assertThrows(IllegalArgumentException.class, 
				() -> {newAppointment.setAppointmentDate(null);});

	}
	
	@Test
	void failSetDescription() throws Exception {
		
		Appointment newAppointment = new Appointment("1", future, "Ryan's road test");
		
		assertThrows(IllegalArgumentException.class, 
				() -> {newAppointment.setAppointmentDescription(null);});
		
		assertThrows(IllegalArgumentException.class, 
				() -> {newAppointment.setAppointmentDescription("");});
		
		assertThrows(IllegalArgumentException.class, 
				() -> {newAppointment.setAppointmentDescription("111111111122222222223333333333444444444455555555556666666666");});
		
	}
}
