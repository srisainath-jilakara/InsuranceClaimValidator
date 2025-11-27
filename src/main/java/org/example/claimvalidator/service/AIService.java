package org.example.claimvalidator.service;

import org.example.claimvalidator.model.Claim;
import org.example.claimvalidator.model.AISuggestion;
import org.example.claimvalidator.model.ValidationResult;

public interface AIService {
    AISuggestion getSuggestion(Claim claim, ValidationResult validationResult);
}
