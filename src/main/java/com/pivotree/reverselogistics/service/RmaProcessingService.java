package com.pivotree.reverselogistics.service;

import com.pivotree.reverselogistics.domain.RmaInspection;
import com.pivotree.reverselogistics.domain.RmaRequest;
import com.pivotree.reverselogistics.domain.RmaStatus;
import com.pivotree.reverselogistics.domain.RoutingDestination;
import com.pivotree.reverselogistics.dto.CreateRmaRequest;
import com.pivotree.reverselogistics.dto.SubmitInspectionRequest;
import com.pivotree.reverselogistics.repository.RmaInspectionRepository;
import com.pivotree.reverselogistics.repository.RmaRequestRepository;
import com.pivotree.reverselogistics.tenant.TenantContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class RmaProcessingService {

    private final RmaRequestRepository rmaRepository;
    private final RmaInspectionRepository inspectionRepository;

    public RmaProcessingService(RmaRequestRepository rmaRepository, RmaInspectionRepository inspectionRepository) {
        this.rmaRepository = rmaRepository;
        this.inspectionRepository = inspectionRepository;
    }

    @Transactional
    public RmaRequest createRmaRequest(CreateRmaRequest request) {
        int calculatedScore = 0;
        if (request.getTotalOrdersForCustomer() > 0) {
            calculatedScore = (request.getPriorReturns() * 100) / request.getTotalOrdersForCustomer();
        }

        if (request.getPriorReturns() >= 4) {
            calculatedScore = Math.max(calculatedScore, 85);
        }

        RmaStatus status = (calculatedScore > 40) ? RmaStatus.FLAGGED_FOR_REVIEW : RmaStatus.APPROVED;
        
        // FIX: Enforce the type-safe RoutingDestination enum constants instead of plain Strings
        RoutingDestination destination = RoutingDestination.MAIN_WAREHOUSE;
        
        if (status == RmaStatus.FLAGGED_FOR_REVIEW) {
            destination = RoutingDestination.REFURBISH_CENTER; // Triage center for fraud containment
        } else if ("DAMAGED".equals(request.getItemCondition())) {
            destination = RoutingDestination.REFURBISH_CENTER; // Direct route to repair lines
        }

        RmaRequest rma = new RmaRequest();
        rma.setTenantId(TenantContext.getCurrentTenant());
        rma.setOrderId(request.getOrderId());
        rma.setCustomerId(request.getCustomerId());
        
        rma.setStatus(status);
        rma.setRiskScore(BigDecimal.valueOf(calculatedScore));
        rma.setRoutingDestination(destination); // Compiles perfectly now

        return rmaRepository.save(rma);
    }

    public List<RmaRequest> findReturnsForTenant(String tenantId) {
        return rmaRepository.findByTenantId(tenantId);
    }

    @Transactional
    public RmaInspection submitInspection(UUID rmaId, SubmitInspectionRequest request) {
        RmaRequest rma = rmaRepository.findById(rmaId)
                .orElseThrow(() -> new IllegalArgumentException("RMA request not found: " + rmaId));

        if ("PASSED".equals(request.getItemCondition())) {
            rma.setStatus(RmaStatus.APPROVED);
            rma.setRoutingDestination(RoutingDestination.MAIN_WAREHOUSE); // FIX: Type-safe enum reassignment
            rmaRepository.save(rma);
        }

        RmaInspection inspection = new RmaInspection();
        inspection.setRmaId(rma.getId());
        inspection.setInspectorId(request.getInspectorId());
        inspection.setChecklistResults(request.getChecklistResults());
        inspection.setItemCondition(request.getItemCondition());

        return inspectionRepository.save(inspection);
    }
}