package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProviderIdRuleTest {

    private ProviderIdRule rule;

    @BeforeEach
    void setUp() {
        rule = new ProviderIdRule();
    }

    @Test
    void whenProviderIdHasInvalidFormat_shouldAddError() {
        Claim claim = new Claim();
        claim.setProviderId("PRV-1");
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertFalse(result.isValid());
        assertEquals("Provider ID format must be PRV-###", result.getErrors().get(0).getMessage());
    }

    @Test
    void whenProviderIdIsUnknown_shouldAddError() {
        Claim claim = new Claim();
        claim.setProviderId("PRV-999");
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertFalse(result.isValid());
        assertEquals("Provider ID not found in the known list", result.getErrors().get(0).getMessage());
    }

    @Test
    void whenProviderIdIsValid_shouldBeValid() {
        Claim claim = new Claim();
        claim.setProviderId("PRV-001");
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertTrue(result.isValid());
    }
}
