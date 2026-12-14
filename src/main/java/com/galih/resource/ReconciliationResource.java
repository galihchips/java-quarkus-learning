package com.galih.resource;

import com.galih.dto.ReconciliationResponse;
import com.galih.service.ReconciliationService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/reconciliation")
@Produces(MediaType.APPLICATION_JSON)
public class ReconciliationResource {
    @Inject
    ReconciliationService service;

    @GET
    public List<ReconciliationResponse> getReconciliations() {
        return service.getReconciliations();
    }

}