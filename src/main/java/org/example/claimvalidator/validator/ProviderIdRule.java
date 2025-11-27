package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProviderIdRule extends AbstractValidationRule {
    private static final String RULE_ID = "R003"; // As per prompt, though ID seems duplicated
    private static final List<String> KNOWN_PROVIDERS = List.of("PRV-001", "PRV-002", "PRV-003");

    @Override
    public void validate(Claim claim, ValidationResult result) {
        String providerId = claim.getProviderId();
        if (providerId == null || providerId.trim().isEmpty()) {
            return; // Handled by RequiredFieldsRule
        }

        if (!providerId.matches("^PRV-\\d{3}$")) {
            addError(result, "provider_id", "Provider ID format must be PRV-###");
        } else if (!KNOWN_PROVIDERS.contains(providerId)) {
            addError(result, "provider_id", "Provider ID not found in the known list");
        }
    }

    @Override
    public String getRuleId() {
        return RULE_ID;
    }
}
