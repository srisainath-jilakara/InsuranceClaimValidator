package org.example.claimvalidator.service;

import org.example.claimvalidator.config.RuleConfig;
import org.example.claimvalidator.config.ValidationRuleProperties;
import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.ValidationResult;
import org.example.claimvalidator.validator.ValidationRule;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ValidationService {
    private final List<ValidationRule> rules;
    private final AIService aiService;
    private final ValidationRuleProperties ruleProperties;

    public ValidationService(List<ValidationRule> rules, AIService aiService, ValidationRuleProperties ruleProperties) {
        this.rules = rules;
        this.aiService = aiService;
        this.ruleProperties = ruleProperties;
    }

    public List<ValidationResult> validateClaims(List<Claim> claims) {
        return claims.stream()
                .map(this::validateClaim)
                .collect(Collectors.toList());
    }

    private ValidationResult validateClaim(Claim claim) {
        ValidationResult result = new ValidationResult(claim.getClaimId());

        for (ValidationRule rule : rules) {
            RuleConfig config = ruleProperties.getRules().get(rule.getRuleId());
            if (config != null && config.isEnabled()) {
                rule.validate(claim, result);
            }
        }

        if (result.isValid()) {
            result.setStatus("valid");
        } else {
            result.setStatus("invalid");
            result.setAiSuggestion(aiService.getSuggestion(claim, result));
        }

        return result;
    }
}
