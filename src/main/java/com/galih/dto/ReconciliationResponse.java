package com.galih.dto;

import java.time.LocalDate;

public record ReconciliationResponse(
        String reconId,
        String fileName,
        LocalDate reconDate,
        String status,
        String uploadedBy
) {}