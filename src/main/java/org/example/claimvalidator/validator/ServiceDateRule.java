package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.springframework.stereotype.Component;

@Component
public class ServiceDateRule extends AbstractValidationRule {
    private static final String RULE_ID = "R001";

    @Override
    public void validate(Claim claim, ValidationResult result) {
        if (claim.getServiceDate() != null && claim.getSubmissionDate() != null) {
            if (claim.getServiceDate().isAfter(claim.getSubmissionDate())) {
                addError(result, "service_date", "Service date cannot be after submission date");
            }
        }
    }

    @Override
    public String getRuleId() {
        return RULE_ID;
    }
}
