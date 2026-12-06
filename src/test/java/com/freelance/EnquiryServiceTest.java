package com.freelance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class EnquiryServiceTest {

    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldReturnTotalEnquiries() {

        // Arrange: Prepare test data
        EnquiryService service = new EnquiryService();

        Enquiry e1 = new Enquiry("ENQ101", "Website development");
        Enquiry e2 = new Enquiry("ENQ102", "Mobile application");

        // Act: Execute the method
        service.addEnquiry(e1);
        service.addEnquiry(e2);

        // Assert: Verify the result
        assertEquals(2, service.getTotalEnquiries());
    }

    @Test
public void shouldReturnTrueWhenEnquiryExists() {

    // Arrange
    EnquiryService service = new EnquiryService();
    Enquiry e1 = new Enquiry("ENQ101", "Website development");

    // Act
    service.addEnquiry(e1);

    // Assert
    assertTrue(service.enquiryExists("ENQ101"));
}

@Test
public void shouldReturnFalseWhenEnquiryAlreadyExists() {

    // Arrange
    EnquiryService service = new EnquiryService();
    Enquiry e1 = new Enquiry("ENQ101", "Website development");
Enquiry e2 = new Enquiry("ENQ101", "Mobile development");
    // Act
    service.addEnquiry(e1);
   
    // Assert
    assertFalse(service.addEnquiry(e2));
}


@Test
public void shouldReturntrueWhenEnquiryRemainsUnchanged() {

    // Arrange
    EnquiryService service = new EnquiryService();
    Enquiry e1 = new Enquiry("ENQ101", "Website development");
    Enquiry e2 = new Enquiry("ENQ101", "Mobile development");
    // Act
    service.addEnquiry(e1);
   
    // Assert
    assertFalse(service.addEnquiry(e2));
    assertEquals("Website development",service.findEnquiryById("ENQ101").getDescription());
}


@Test
public void shouldthrowExceptionWhenEnquiryNull() {

    // Arrange
    EnquiryService service = new EnquiryService();    
    // Act
    assertThrows(IllegalArgumentException.class, () -> {
    service.addEnquiry(null);
});
}

@Test
public void shouldthrowExceptionWhenEnquiryBlank() {

  
    assertThrows(IllegalArgumentException.class, () -> {
    new Enquiry(" ", "Website development");
});

}
@Test
public void shouldThrowExceptionWhenEnquiryIdIsNull() {

    // Arrange
    assertThrows(IllegalArgumentException.class, () -> {
    new Enquiry(null, "Website development");
});
}


@Test
public void shouldFindEnquiryById() {

    // Arrange
    EnquiryService service = new EnquiryService();   
    Enquiry e1 = new Enquiry("ENQ101", "Website development"); 
    // Act
    service.addEnquiry(e1);

    //assert
   assertEquals("Website development", service.findEnquiryById("ENQ101").getDescription());
}

@Test
public void shouldReturnNullWhenEnquiryIdDoesNotExist() {

    // Arrange
    EnquiryService service = new EnquiryService();   
    //Enquiry e1 = new Enquiry("ENQ101", "Website development"); 
    // Act
   // service.addEnquiry(e1);

    //assert
   assertNull(service.findEnquiryById("Enq998"));
}

@Test
public void shouldReturnEnquiriesByStatus() {

    // Arrange
    EnquiryService service = new EnquiryService();   
    Enquiry e1 = new Enquiry("ENQ101", "Website development");
     Enquiry e2 = new Enquiry("ENQ102", "Mobile development");
    
    // Act
    service.addEnquiry(e1);
    service.addEnquiry(e2);
   e2.setStatus(EnquiryStatus.IN_PROGRESS);

   List<Enquiry> result = service.getEnquiriesByStatus(EnquiryStatus.NEW);

    //assert
   assertEquals(1,result.size());
   assertEquals("ENQ101",result.get(0).getEnquiryId());
}

@Test
public void shouldUpdateEnquiryStatusSuccessfully() {

    // Arrange
    EnquiryService service = new EnquiryService();   
    Enquiry e1 = new Enquiry("ENQ101", "Website development");
     //Enquiry e2 = new Enquiry("ENQ102", "Mobile development");
    
    // Act
    service.addEnquiry(e1);

    //assert
   assertTrue(service.updateEnquiryStatus("ENQ101", EnquiryStatus.COMPLETED));
   assertEquals(EnquiryStatus.COMPLETED,service.findEnquiryById("ENQ101").getStatus());
}

@Test
public void shouldReturnFalseWhenUpdatingNonExistingEnquiry() {

    // Arrange
    EnquiryService service = new EnquiryService();   
    

    //assert
   assertFalse(service.updateEnquiryStatus("ENQ999", EnquiryStatus.COMPLETED));
   
}

@Test
public void shouldThrowExceptionWhenDescriptionIsBlank() {

    // Act
    assertThrows(IllegalArgumentException.class, () -> {
    new Enquiry("ENQ103", " ");
});

}

@Test
public void shouldThrowExceptionWhenDescriptionIsNull() {

    // Act
    assertThrows(IllegalArgumentException.class, () -> {
    new Enquiry("ENQ103", null);
});


}

@Test 
public void shouldCheckCallback() {
    // Arrange
    EnquiryService service = new EnquiryService();
    Enquiry e1 = new Enquiry("ENQ101", "Website development");
    Enquiry e2 = new Enquiry("ENQ101", "Mobile application");
 //  Consumer<Enquiry> onAdded = (enquiry) -> System.out.println("ADDED: " + enquiry.getEnquiryId());

    AtomicInteger callbackCount = new AtomicInteger(0);
    Consumer<Enquiry> countingCallback = (enquiry) -> callbackCount.incrementAndGet();
    
    // Act
    boolean result1 = service.addEnquiry(e1, countingCallback); // This should trigger the callback
    boolean result2 = service.addEnquiry(e2, countingCallback); // This should not trigger the callback since it's a duplicate

    // Assert
    assertTrue(result1);
    assertFalse(result2);   
    assertEquals(1, callbackCount.get());
    assertThrows(IllegalArgumentException.class, () -> {
        service.addEnquiry(e1, null);
    });
}
@Test 
public void shouldThrowExceptionWhenCallbackIsNull() {
    // Arrange
    EnquiryService service = new EnquiryService();
    Enquiry e1 = new Enquiry("ENQ101", "Website development");
 
    assertThrows(IllegalArgumentException.class, () -> {
        service.addEnquiry(e1, null);
    });
}
@Test 
public void shouldCheckForEachEnquiry(){

    // Arrange
    EnquiryService service = new EnquiryService();
    Enquiry e1 = new Enquiry("ENQ101", "Website development");
    Enquiry e2 = new Enquiry("ENQ102", "Mobile application");
    service.addEnquiry(e1);
    service.addEnquiry(e2);

    Set<String> enquiryIds = new HashSet<>();
    Consumer<Enquiry> collectEnquiryIds=(enquiry)->enquiryIds.add(enquiry.getEnquiryId());

  
    // Act
    service.forEachEnquiry(collectEnquiryIds);

    // Assert
    assertEquals(2, enquiryIds.size());
    assertTrue(enquiryIds.contains("ENQ101"));
    assertTrue(enquiryIds.contains("ENQ102"));
}

@Test 
public void shouldThrowExceptionWhenForEachConsumerIsNull() {
    // Arrange
    EnquiryService service = new EnquiryService();
    Enquiry e1 = new Enquiry("ENQ101", "Website development");
    service.addEnquiry(e1);

    assertThrows(IllegalArgumentException.class, () -> {
        service.forEachEnquiry(null);
    });
}
}