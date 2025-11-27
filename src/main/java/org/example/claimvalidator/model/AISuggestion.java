package org.example.claimvalidator.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AISuggestion {
    @JsonProperty("corrected_fields")
    private Map<String, Object> correctedFields;

    @JsonProperty("note")
    private String note;
}
