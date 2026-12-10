package com.freelance.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import com.freelance.domain.Enquiry;
import com.freelance.domain.EnquiryStatus;
import com.freelance.exception.EnquiryNotFoundException;
import com.freelance.exception.InvalidEnquiryException;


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
        Optional<Enquiry> enquiryOptional = service.findEnquiryById("ENQ101");
        assertEquals("Website development", enquiryOptional.map(Enquiry::getDescription).orElseThrow());
    }

    @ParameterizedTest
    @ValueSource(strings = { " " })
    @NullAndEmptySource
    public void shouldThrowExceptionWhenEnquiryIdIsInvalid(String invalidId) {

        assertThrows(InvalidEnquiryException.class, () -> {
            new Enquiry(invalidId, "Website development");
        });

    }

    @Test
    public void shouldFindEnquiryById() {

        // Arrange
        EnquiryService service = new EnquiryService();
        Enquiry e1 = new Enquiry("ENQ101", "Website development");
        // Act
        service.addEnquiry(e1);

        Optional<Enquiry> enquiryOptional = service.findEnquiryById("ENQ101");
        // assert
        assertEquals("Website development", enquiryOptional.map(Enquiry::getDescription).orElseThrow());
    }

    @Test
    public void shouldReturnSameEnquiryWhenFound() {

        // Arrange
        EnquiryService service = new EnquiryService();
        Enquiry e1 = new Enquiry("ENQ101", "Website development");
        // Act
        service.addEnquiry(e1);

        Enquiry enquiry = service.requireEnquiryById("ENQ101");
        // assert
        assertSame(e1, enquiry);
    }

    @Test
    public void shouldThrowEnquiryNotFoundExceptionWhenEnquiryIdDoesNotExist() {

        // Arrange
        EnquiryService service = new EnquiryService();

        // Act & Assert
        assertThrows(EnquiryNotFoundException.class, () -> {
            service.requireEnquiryById("ENQ999");
        });
    }

    @Test
    public void shouldReturnEmptyOptionalWhenEnquiryIdDoesNotExist() {

        // Arrange
        EnquiryService service = new EnquiryService();

        Optional<Enquiry> enquiryOptional = service.findEnquiryById("Enq998");

        // assert
        assertTrue(enquiryOptional.isEmpty());
    }

    public static Stream<Arguments> statusAndExpectedCount() {
        return Stream.of(
                Arguments.of(EnquiryStatus.NEW, 1),
                Arguments.of(EnquiryStatus.IN_PROGRESS, 1),
                Arguments.of(EnquiryStatus.COMPLETED, 1),
                Arguments.of(EnquiryStatus.CLOSED, 0));
    }

    @ParameterizedTest
    @MethodSource("statusAndExpectedCount")
    public void shouldReturnEnquiriesByStatus(EnquiryStatus status, int expectedCount) {

        EnquiryService service = new EnquiryService();
        Enquiry e1 = new Enquiry("ENQ101", "Website development");
        Enquiry e2 = new Enquiry("ENQ102", "Mobile development");
        Enquiry e3 = new Enquiry("ENQ103", "SEO optimization");
        // Act
        service.addEnquiry(e1);
        service.addEnquiry(e2);
        e2.setStatus(EnquiryStatus.IN_PROGRESS);
        service.addEnquiry(e3);
        e3.setStatus(EnquiryStatus.COMPLETED);

        List<Enquiry> result = service.getEnquiriesByStatus(status);

        // assert
        assertEquals(expectedCount, result.size());
    }

    @ParameterizedTest
    @EnumSource(EnquiryStatus.class)
    public void shouldUpdateEnquiryStatusForEveryValidStatus(EnquiryStatus newStatus) {

        // Arrange
        EnquiryService service = new EnquiryService();
        Enquiry e1 = new Enquiry("ENQ101", "Website development");

        // Act
        service.addEnquiry(e1);

        // assert

        assertTrue(service.updateEnquiryStatus("ENQ101", newStatus));
        Optional<Enquiry> enquiryOptional = service.findEnquiryById("ENQ101");
        assertEquals(newStatus, enquiryOptional.map(Enquiry::getStatus).orElseThrow());
    }

    @Test
    public void shouldReturnFalseWhenUpdatingNonExistingEnquiry() {

        // Arrange
        EnquiryService service = new EnquiryService();

        // assert
        assertFalse(service.updateEnquiryStatus("ENQ999", EnquiryStatus.COMPLETED));

    }

    @Test
    public void shouldThrowExceptionWhenDescriptionIsBlank() {

        // Act
        assertThrows(InvalidEnquiryException.class, () -> {
            new Enquiry("ENQ103", " ");
        });

    }

    @Test
    public void shouldThrowExceptionWhenDescriptionIsNull() {

        // Act
        assertThrows(InvalidEnquiryException.class, () -> {
            new Enquiry("ENQ103", null);
        });

    }

    @Test
    public void shouldCheckCallback() {
        // Arrange
        EnquiryService service = new EnquiryService();
        Enquiry e1 = new Enquiry("ENQ101", "Website development");
        Enquiry e2 = new Enquiry("ENQ101", "Mobile application");

        AtomicInteger callbackCount = new AtomicInteger(0);
        Consumer<Enquiry> countingCallback = (enquiry) -> callbackCount.incrementAndGet();

        // Act
        boolean result1 = service.addEnquiry(e1, countingCallback); // This should trigger the callback
        boolean result2 = service.addEnquiry(e2, countingCallback); // This should not trigger the callback since it's a
                                                                    // duplicate

        // Assert
        assertTrue(result1);
        assertFalse(result2);
        assertEquals(1, callbackCount.get());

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
    public void shouldCheckForEachEnquiry() {

        // Arrange
        EnquiryService service = new EnquiryService();
        Enquiry e1 = new Enquiry("ENQ101", "Website development");
        Enquiry e2 = new Enquiry("ENQ102", "Mobile application");
        service.addEnquiry(e1);
        service.addEnquiry(e2);

        Set<String> enquiryIds = new HashSet<>();
        Consumer<Enquiry> collectEnquiryIds = (enquiry) -> enquiryIds.add(enquiry.getEnquiryId());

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

    @Test
    public void shouldThrowExceptionWhenUpdatingStatusWithNullStatus() {
        // Arrange
        EnquiryService service = new EnquiryService();

        // Act & Assert
        assertThrows(InvalidEnquiryException.class, () -> {
            service.updateEnquiryStatus("ENQ999", null);
        });
    }

    @Test
    public void shouldThrowExceptionWhenBlankEnquiryIdIsPassedForStatusUpdate() {
        // Arrange
        EnquiryService service = new EnquiryService();

        // Act & Assert
        assertThrows(InvalidEnquiryException.class, () -> {
            service.updateEnquiryStatus(" ", EnquiryStatus.COMPLETED);
        });
    }

    @Test
    public void shouldThrowExceptionWhenNullEnquiryIdIsPassedForStatusUpdate() {
        // Arrange
        EnquiryService service = new EnquiryService();

        // Act & Assert
        assertThrows(InvalidEnquiryException.class, () -> {
            service.updateEnquiryStatus(null, EnquiryStatus.COMPLETED);
        });
    }

    @Test
    public void shouldThrowInvalidEnquiryExceptionWhenCreatedDateIsNull() {

        // Act & Assert
        assertThrows(InvalidEnquiryException.class, () -> {
            new Enquiry("ENQ106", "Cloud services", null);
        });
    }

    @Test
    public void shouldGetEnquiryCountsByStatus() {
        // Arrange
        EnquiryService service = new EnquiryService();
        Enquiry e1 = new Enquiry("ENQ101", "Website development");
        Enquiry e2 = new Enquiry("ENQ102", "Mobile application");
        Enquiry e3 = new Enquiry("ENQ103", "SEO optimization");
        Enquiry e4 = new Enquiry("ENQ104", "Digital marketing");
        service.addEnquiry(e1);
        service.addEnquiry(e2);
        
        service.addEnquiry(e3);
        e3.setStatus(EnquiryStatus.IN_PROGRESS);
        service.addEnquiry(e4);
        e4.setStatus(EnquiryStatus.COMPLETED);

        // Act
        Map<EnquiryStatus, Long> countsByStatus = service.getEnquiryCountsByStatus();

        // Assert
        assertFalse(countsByStatus.containsKey(EnquiryStatus.CLOSED));
        assertEquals(2, countsByStatus.getOrDefault(EnquiryStatus.NEW, 0L));
        assertEquals(1, countsByStatus.getOrDefault(EnquiryStatus.IN_PROGRESS, 0L));
        assertEquals(1, countsByStatus.getOrDefault(EnquiryStatus.COMPLETED, 0L));
    }
}