package org.example.claimvalidator.validator;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Component
public class DiagnosisProcedureRule extends AbstractValidationRule {
    private static final String RULE_ID = "R003";

    // Mock data for CPT-DX compatibility
    private static final Map<String, List<String>> CPT_DX_MAP = Map.of(
            "99214", List.of("M54.2", "J06.9"),
            "99213", List.of("R51", "J00")
    );

    @Override
    public void validate(Claim claim, ValidationResult result) {
        if (claim.getProcedureCodes() == null || claim.getDiagnosisCodes() == null) {
            return; // Handled by RequiredFieldsRule
        }

        for (String procCode : claim.getProcedureCodes()) {
            List<String> allowedDxCodes = CPT_DX_MAP.getOrDefault(procCode, Collections.emptyList());
            for (String dxCode : claim.getDiagnosisCodes()) {
                if (!allowedDxCodes.contains(dxCode)) {
                    addError(result, "diagnosis_codes", String.format("%s is not a valid diagnosis for CPT %s", dxCode, procCode));
                }
            }
        }
    }

    @Override
    public String getRuleId() {
        return RULE_ID;
    }
}
