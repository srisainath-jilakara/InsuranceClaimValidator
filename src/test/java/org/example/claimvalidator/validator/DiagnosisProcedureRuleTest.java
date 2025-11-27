package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DiagnosisProcedureRuleTest {

    private DiagnosisProcedureRule rule;

    @BeforeEach
    void setUp() {
        rule = new DiagnosisProcedureRule();
    }

    @Test
    void whenDxCodeIsNotValidForCptCode_shouldAddError() {
        Claim claim = new Claim();
        claim.setProcedureCodes(List.of("99214"));
        claim.setDiagnosisCodes(List.of("R51")); // R51 is not valid for 99214 in mock data
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertFalse(result.isValid());
        assertEquals(1, result.getErrors().size());
        assertEquals("R003", result.getErrors().get(0).getRuleId());
    }

    @Test
    void whenDxCodeIsValidForCptCode_shouldBeValid() {
        Claim claim = new Claim();
        claim.setProcedureCodes(List.of("99214"));
        claim.setDiagnosisCodes(List.of("M54.2")); // M54.2 is valid for 99214
        ValidationResult result = new ValidationResult(claim.getClaimId());

        rule.validate(claim, result);

        assertTrue(result.isValid());
    }
}
