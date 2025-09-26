package com.infosys.workitem_service.repository;

import com.infosys.workitem_service.model.WorkItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkItemRepository extends JpaRepository<WorkItem, String> {
}

