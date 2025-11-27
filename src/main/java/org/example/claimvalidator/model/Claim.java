package org.example.claimvalidator.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Claim {
    @JsonProperty("claim_id")
    private String claimId;

    @JsonProperty("member_id")
    private String memberId;

    @JsonProperty("provider_id")
    private String providerId;

    @JsonProperty("submission_date")
    private LocalDate submissionDate;

    @JsonProperty("service_date")
    private LocalDate serviceDate;

    @JsonProperty("diagnosis_codes")
    private List<String> diagnosisCodes;

    @JsonProperty("procedure_codes")
    private List<String> procedureCodes;
}
