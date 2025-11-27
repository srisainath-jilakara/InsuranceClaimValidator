package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.function.Function;

@Component
public class RequiredFieldsRule extends AbstractValidationRule {
    private static final String RULE_ID = "R004";

    @Override
    public void validate(Claim claim, ValidationResult result) {
        checkStringField(claim, "claim_id", Claim::getClaimId, result);
        checkStringField(claim, "member_id", Claim::getMemberId, result);
        checkStringField(claim, "provider_id", Claim::getProviderId, result);
        checkObjectField(claim, "submission_date", Claim::getSubmissionDate, result);
        checkObjectField(claim, "service_date", Claim::getServiceDate, result);
        checkCollectionField(claim, "procedure_codes", Claim::getProcedureCodes, result);
        checkCollectionField(claim, "diagnosis_codes", Claim::getDiagnosisCodes, result);
    }

    private void checkStringField(Claim claim, String fieldName, Function<Claim, String> getter, ValidationResult result) {
        if (getter.apply(claim) == null || getter.apply(claim).trim().isEmpty()) {
            addError(result, fieldName, "Required field is missing or empty");
        }
    }

    private void checkObjectField(Claim claim, String fieldName, Function<Claim, ?> getter, ValidationResult result) {
        if (getter.apply(claim) == null) {
            addError(result, fieldName, "Required field is missing or empty");
        }
    }

    private void checkCollectionField(Claim claim, String fieldName, Function<Claim, ? extends Collection<?>> getter, ValidationResult result) {
        Collection<?> collection = getter.apply(claim);
        if (collection == null || collection.isEmpty()) {
            addError(result, fieldName, "Required field is missing or empty");
        }
    }

    @Override
    public String getRuleId() {
        return RULE_ID;
    }
}
