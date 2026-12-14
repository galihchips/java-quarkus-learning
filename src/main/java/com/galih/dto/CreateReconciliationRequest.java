package com.galih.dto;

import com.galih.validation.ValidFileExtension;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateReconciliationRequest(
        @NotBlank(message = "File name is required")
        @Size(max = 100, message = "File name must not exceed 100 characters")
        @ValidFileExtension
        String fileName,

        @NotBlank(message = "Uploaded by is required")
        @Size(min = 3, max = 50, message = "Uploaded by must be between 3 and 50 characters")
        String uploadedBy,

        @Size(max = 255, message = "Description must not exceed 255 characters")
        String description
) {}
