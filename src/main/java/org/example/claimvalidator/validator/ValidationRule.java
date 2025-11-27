package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;

public interface ValidationRule {
    void validate(Claim claim, ValidationResult result);

    String getRuleId();
}
