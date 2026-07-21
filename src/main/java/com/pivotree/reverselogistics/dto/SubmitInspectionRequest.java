package com.pivotree.reverselogistics.dto;

import java.util.Map;

public class SubmitInspectionRequest {
    private String inspectorId;
    private Map<String, Object> checklistResults;
    private String itemCondition;

    // Standard Java Getters and Setters
    public String getInspectorId() { return inspectorId; }
    public void setInspectorId(String inspectorId) { this.inspectorId = inspectorId; }

    public Map<String, Object> getChecklistResults() { return checklistResults; }
    public void setChecklistResults(Map<String, Object> checklistResults) { this.checklistResults = checklistResults; }

    public String getItemCondition() { return itemCondition; }
    public void setItemCondition(String itemCondition) { this.itemCondition = itemCondition; }
}