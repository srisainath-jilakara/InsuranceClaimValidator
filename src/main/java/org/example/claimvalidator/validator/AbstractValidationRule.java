package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationError;
import org.example.claimvalidator.model.ValidationResult;

public abstract class AbstractValidationRule implements ValidationRule {
    protected void addError(ValidationResult result, String field, String message) {
        result.getErrors().add(new ValidationError(field, getRuleId(), message));
    }
}
