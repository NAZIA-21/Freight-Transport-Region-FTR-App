package com.infosys.workitem_service.controller;

import com.infosys.workitem_service.dto.WorkItemDTO;
import com.infosys.workitem_service.service.WorkItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/workitems")
public class WorkItemController {

    @Autowired
    private WorkItemService workItemService;

    @PostMapping
    public WorkItemDTO create(@Valid @RequestBody WorkItemDTO dto) {
        return workItemService.createWorkItem(dto);
    }

    @GetMapping("/{id}")
    public WorkItemDTO getById(@PathVariable String id) {
        return workItemService.getWorkItemById(id);
    }

    @GetMapping
    public List<WorkItemDTO> getAll() {
        return workItemService.getAllWorkItems();
    }

    @PutMapping("/{id}")
    public WorkItemDTO update(@PathVariable String id, @Valid @RequestBody WorkItemDTO dto) {
        return workItemService.updateWorkItem(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        workItemService.deleteWorkItem(id);
    }
}

