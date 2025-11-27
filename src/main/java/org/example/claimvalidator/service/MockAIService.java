package org.example.claimvalidator.service;

import org.example.claimvalidator.model.AISuggestion;
import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class MockAIService implements AIService {

    @Override
    public AISuggestion getSuggestion(Claim claim, ValidationResult validationResult) {
        // This is a mock implementation. A real implementation would call an LLM.
        Map<String, Object> correctedFields = new HashMap<>();
        String note = "Based on common patterns, the following corrections are suggested:";

        validationResult.getErrors().forEach(error -> {
            switch (error.getRuleId()) {
                case "R001":
                    correctedFields.put("service_date", claim.getSubmissionDate().minusDays(1));
                    break;
                case "R003":
                    if ("diagnosis_codes".equals(error.getField())) {
                        correctedFields.put("diagnosis_codes", new String[]{"M54.2"});
                    }
                    break;
            }
        });

        if (correctedFields.isEmpty()) {
            return null; // No suggestions if no correctable errors were found
        }

        return new AISuggestion(correctedFields, note);
    }
}
