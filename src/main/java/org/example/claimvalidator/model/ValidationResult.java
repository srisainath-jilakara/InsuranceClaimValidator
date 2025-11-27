package org.example.claimvalidator.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class ValidationResult {
    @JsonProperty("claim_id")
    private String claimId;

    @JsonProperty("status")
    private String status;

    @JsonProperty("errors")
    private List<ValidationError> errors = new ArrayList<>();

    @JsonProperty("ai_suggestion")
    private AISuggestion aiSuggestion;

    public ValidationResult(String claimId) {
        this.claimId = claimId;
    }

    public boolean isValid() {
        return errors.isEmpty();
    }
}
