package org.example.claimvalidator.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ValidationError {
    @JsonProperty("field")
    private String field;

    @JsonProperty("rule_id")
    private String ruleId;

    @JsonProperty("message")
    private String message;
}
