package com.freelance.domain;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

public class CustomerTest {

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = { " " })
    void shouldThrowExceptionWhenCustomerNameIsInvalid(String name) {
        // Test logic for customer name validation
        
            assertThrows(IllegalArgumentException.class, () -> {
                new Customer("C001", name, "customer@example.com", "1234567890");
            });
    }
}
