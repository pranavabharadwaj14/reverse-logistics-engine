package com.pivotree.reverselogistics.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "rma_inspections")
public class RmaInspection {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "tenant_id")
    private String tenantId;

    @Column(name = "rma_id")
    private UUID rmaId;

    @Column(name = "inspector_id")
    private String inspectorId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "checklist_results", columnDefinition = "jsonb")
    private Map<String, Object> checklistResults;

    @Column(name = "item_condition")
    private String itemCondition;

    // Standard Explicit Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public UUID getRmaId() { return rmaId; }
    public void setRmaId(UUID rmaId) { this.rmaId = rmaId; }

    public String getInspectorId() { return inspectorId; }
    public void setInspectorId(String inspectorId) { this.inspectorId = inspectorId; }

    public Map<String, Object> getChecklistResults() { return checklistResults; }
    public void setChecklistResults(Map<String, Object> checklistResults) { this.checklistResults = checklistResults; }

    public String getItemCondition() { return itemCondition; }
    public void setItemCondition(String itemCondition) { this.itemCondition = itemCondition; }
}