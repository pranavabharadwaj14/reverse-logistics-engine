package com.pivotree.reverselogistics.repository;

import com.pivotree.reverselogistics.domain.RmaRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RmaRequestRepository extends JpaRepository<RmaRequest, UUID> {
    // This allows Spring Data to auto-generate the tenant isolation SQL query
    List<RmaRequest> findByTenantId(String tenantId);
}