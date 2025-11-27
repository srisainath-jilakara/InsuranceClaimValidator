package org.example.claimvalidator.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.Map;

@Data
@Configuration
@ConfigurationProperties(prefix = "validation")
public class ValidationRuleProperties {
    private Map<String, RuleConfig> rules = new HashMap<>();
}
