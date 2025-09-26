package com.infosys.workitem_service.service;

import com.infosys.workitem_service.dto.WorkItemDTO;

import java.util.List;

public interface WorkItemService {
    WorkItemDTO createWorkItem(WorkItemDTO dto);
    WorkItemDTO getWorkItemById(String id);
    List<WorkItemDTO> getAllWorkItems();
    WorkItemDTO updateWorkItem(String id, WorkItemDTO dto);
    void deleteWorkItem(String id);
}

