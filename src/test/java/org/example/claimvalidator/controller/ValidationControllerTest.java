package org.example.claimvalidator.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.claimvalidator.model.Claim;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ValidationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void whenPostInvalidClaim_shouldReturnInvalidWithAISuggestion() throws Exception {
        Claim invalidClaim = new Claim(
                "CLM-001", "MBR-123", "PRV-001",
                LocalDate.of(2025, 9, 15),
                LocalDate.of(2025, 9, 16), // Service date after submission date
                List.of("R51"), // Invalid DX for CPT
                List.of("99214")
        );

        List<Claim> claims = Collections.singletonList(invalidClaim);

        mockMvc.perform(post("/api/v1/claims/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(claims)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].claim_id").value("CLM-001"))
                .andExpect(jsonPath("$[0].status").value("invalid"))
                .andExpect(jsonPath("$[0].errors").isArray())
                .andExpect(jsonPath("$[0].errors[?(@.rule_id == 'R001')]").exists())
                .andExpect(jsonPath("$[0].errors[?(@.rule_id == 'R003')]").exists())
                .andExpect(jsonPath("$[0].ai_suggestion").exists())
                .andExpect(jsonPath("$[0].ai_suggestion.corrected_fields.service_date").value("2025-09-14"));
    }

    @Test
    void whenPostValidClaim_shouldReturnValid() throws Exception {
        Claim validClaim = new Claim(
                "CLM-002", "MBR-456", "PRV-002",
                LocalDate.of(2025, 9, 20),
                LocalDate.of(2025, 9, 18),
                List.of("J06.9"),
                List.of("99214")
        );

        List<Claim> claims = Collections.singletonList(validClaim);

        mockMvc.perform(post("/api/v1/claims/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(claims)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].claim_id").value("CLM-002"))
                .andExpect(jsonPath("$[0].status").value("valid"))
                .andExpect(jsonPath("$[0].errors").isEmpty());
    }
}
