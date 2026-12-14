package com.galih.resource;

import com.galih.dto.CreateReconciliationRequest;
import com.galih.dto.ReconciliationResponse;
import com.galih.service.ReconciliationService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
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
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public ReconciliationResponse createReconciliation(
            @Valid CreateReconciliationRequest request
    ) {
        return service.createReconciliation(request);
    }

}