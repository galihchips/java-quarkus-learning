package com.galih.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Locale;

public class FileExtensionValidator
        implements ConstraintValidator<ValidFileExtension, String> {

    @Override
    public boolean isValid(
            String value,
            ConstraintValidatorContext context
    ) {
        // Mandatory validation is handled by @NotBlank
        if (value == null) {
            return true;
        }

        String normalized = value.toLowerCase(Locale.ROOT);

        return normalized.endsWith(".xls")
                || normalized.endsWith(".xlsx")
                || normalized.endsWith(".csv");
    }
}