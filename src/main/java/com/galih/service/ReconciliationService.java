package com.galih.service;

import com.galih.dto.CreateReconciliationRequest;
import com.galih.dto.ReconciliationResponse;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@ApplicationScoped
public class ReconciliationService {
    public List<ReconciliationResponse> getReconciliations() {
        List<String> files = List.of(
                "mandiri.xls",
                "bni.xls",
                "btn.xls",
                "report.pdf",
                "notes.txt"
        );

        return files.stream()
                .filter(file -> {
                    String normalized = file.toLowerCase(Locale.ROOT);

                    return normalized.endsWith(".xls")
                            || normalized.endsWith(".csv")
                            || normalized.endsWith(".xlsx");
                })
                .map(fileName -> new ReconciliationResponse(
                        UUID.randomUUID().toString(),
                        fileName,
                        LocalDate.now(),
                        "completed",
                        "Galih"
                ))
                .toList();
    }
    public ReconciliationResponse createReconciliation(CreateReconciliationRequest request) {
        return new ReconciliationResponse(
                UUID.randomUUID().toString(),
                request.fileName(),
                LocalDate.now(),
                "PENDING",
                request.uploadedBy()
        );
    }
}