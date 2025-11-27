package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RequiredFieldsRuleTest {

    private RequiredFieldsRule rule;

    @BeforeEach
    void setUp() {
        rule = new RequiredFieldsRule();
    }

    @Test
    void whenAllFieldsArePresent_shouldBeValid() {
        Claim claim = new Claim(
                "CLM-001", "MBR-123", "PRV-001",
                LocalDate.now(), LocalDate.now(),
                List.of("R51"), List.of("99214")
        );
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertTrue(result.isValid());
    }

    @Test
    void whenClaimIdIsMissing_shouldAddError() {
        Claim claim = new Claim(
                null, "MBR-123", "PRV-001",
                LocalDate.now(), LocalDate.now(),
                List.of("R51"), List.of("99214")
        );
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertFalse(result.isValid());
        assertEquals(1, result.getErrors().size());
        assertEquals("claim_id", result.getErrors().get(0).getField());
    }

    @Test
    void whenProcedureCodesAreEmpty_shouldAddError() {
        Claim claim = new Claim(
                "CLM-001", "MBR-123", "PRV-001",
                LocalDate.now(), LocalDate.now(),
                List.of("R51"), Collections.emptyList()
        );
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertFalse(result.isValid());
        assertEquals("procedure_codes", result.getErrors().get(0).getField());
    }
}
