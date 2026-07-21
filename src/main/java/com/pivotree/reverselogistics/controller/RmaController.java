package com.pivotree.reverselogistics.controller;

import com.pivotree.reverselogistics.domain.RmaInspection;
import com.pivotree.reverselogistics.domain.RmaRequest;
import com.pivotree.reverselogistics.dto.CreateRmaRequest;
import com.pivotree.reverselogistics.dto.SubmitInspectionRequest;
import com.pivotree.reverselogistics.service.RmaProcessingService;
import com.pivotree.reverselogistics.tenant.TenantContext;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/rma")
public class RmaController {

    private final RmaProcessingService rmaService;

    // Standard Java Constructor (Bypasses Lombok compilation issues)
    public RmaController(RmaProcessingService rmaService) {
        this.rmaService = rmaService;
    }

    // Ingests New Returns from the Frontend Form
    @PostMapping
    public ResponseEntity<RmaRequest> createRma(@RequestBody CreateRmaRequest request) {
        RmaRequest created = rmaService.createRmaRequest(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // Secure Read Endpoint - Pulls data filtered strictly by the current tenant context
    @GetMapping
    public ResponseEntity<List<RmaRequest>> getActiveReturns() {
        String secureTenantId = TenantContext.getCurrentTenant();
        if (secureTenantId == null || secureTenantId.isBlank()) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        List<RmaRequest> rmas = rmaService.findReturnsForTenant(secureTenantId);
        return ResponseEntity.ok(rmas);
    }

    // Ingests Warehouse Item Inspections
    @PostMapping("/{rmaId}/inspections")
    public ResponseEntity<RmaInspection> submitInspection(
            @PathVariable UUID rmaId,
            @RequestBody SubmitInspectionRequest request) {
        RmaInspection inspection = rmaService.submitInspection(rmaId, request);
        return new ResponseEntity<>(inspection, HttpStatus.CREATED);
    }
}