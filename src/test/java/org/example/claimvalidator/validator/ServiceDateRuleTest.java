package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ServiceDateRuleTest {

    private ServiceDateRule rule;

    @BeforeEach
    void setUp() {
        rule = new ServiceDateRule();
    }

    @Test
    void whenServiceDateIsAfterSubmissionDate_shouldAddError() {
        Claim claim = new Claim();
        claim.setSubmissionDate(LocalDate.of(2023, 1, 15));
        claim.setServiceDate(LocalDate.of(2023, 1, 16));
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertFalse(result.isValid());
        assertEquals(1, result.getErrors().size());
        assertEquals("R001", result.getErrors().get(0).getRuleId());
    }

    @Test
    void whenServiceDateIsSameAsSubmissionDate_shouldBeValid() {
        Claim claim = new Claim();
        claim.setSubmissionDate(LocalDate.of(2023, 1, 15));
        claim.setServiceDate(LocalDate.of(2023, 1, 15));
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertTrue(result.isValid());
    }

    @Test
    void whenServiceDateIsBeforeSubmissionDate_shouldBeValid() {
        Claim claim = new Claim();
        claim.setSubmissionDate(LocalDate.of(2023, 1, 15));
        claim.setServiceDate(LocalDate.of(2023, 1, 14));
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertTrue(result.isValid());
    }
}
