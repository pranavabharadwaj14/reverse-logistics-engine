package com.pivotree.reverselogistics.repository;

import com.pivotree.reverselogistics.domain.RmaInspection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RmaInspectionRepository extends JpaRepository<RmaInspection, UUID> {

    List<RmaInspection> findByRmaId(UUID rmaId);
}
