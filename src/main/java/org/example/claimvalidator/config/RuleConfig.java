package org.example.claimvalidator.config;

import lombok.Data;

@Data
public class RuleConfig {
    private boolean enabled = true;
    private String severity = "error"; // 'error' or 'warning'
}
