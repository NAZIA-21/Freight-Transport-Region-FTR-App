package com.infosys.workitem_service.service.impl;

import com.infosys.workitem_service.dto.WorkItemDTO;
import com.infosys.workitem_service.exception.ResourceNotFoundException;
import com.infosys.workitem_service.model.WorkItem;
import com.infosys.workitem_service.repository.WorkItemRepository;
import com.infosys.workitem_service.service.WorkItemService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WorkItemServiceImpl implements WorkItemService {

    @Autowired
    private WorkItemRepository workItemRepository;

    @Override
    public WorkItemDTO createWorkItem(WorkItemDTO dto) {
        WorkItem workItem = new WorkItem();
        BeanUtils.copyProperties(dto, workItem);
        workItemRepository.save(workItem);
        return toDTO(workItem);
    }

    @Override
    public WorkItemDTO getWorkItemById(String id) {
        WorkItem workItem = workItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WorkItem not found: " + id));
        return toDTO(workItem);
    }

    @Override
    public List<WorkItemDTO> getAllWorkItems() {
        return workItemRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public WorkItemDTO updateWorkItem(String id, WorkItemDTO dto) {
        WorkItem existing = workItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WorkItem not found: " + id));
        BeanUtils.copyProperties(dto, existing);
        existing.setWorkitemId(id);
        workItemRepository.save(existing);
        return toDTO(existing);
    }

    @Override
    public void deleteWorkItem(String id) {
        if (!workItemRepository.existsById(id)) {
            throw new ResourceNotFoundException("WorkItem not found: " + id);
        }
        workItemRepository.deleteById(id);
    }

    private WorkItemDTO toDTO(WorkItem entity) {
        WorkItemDTO dto = new WorkItemDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }
}

