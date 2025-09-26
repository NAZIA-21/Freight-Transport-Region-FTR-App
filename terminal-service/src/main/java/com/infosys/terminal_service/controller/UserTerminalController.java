package com.infosys.terminal_service.controller;

import com.infosys.terminal_service.dto.UserTerminalDTO;
import com.infosys.terminal_service.service.UserTerminalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/terminals")
public class UserTerminalController {

    @Autowired
    private UserTerminalService terminalService;

    @PostMapping
    public UserTerminalDTO createTerminal(@Valid @RequestBody UserTerminalDTO dto) {
        return terminalService.createTerminal(dto);
    }

    @GetMapping("/{terminalId}")
    public UserTerminalDTO getTerminalById(@PathVariable String terminalId) {
        return terminalService.getTerminalById(terminalId);
    }

    @GetMapping
    public List<UserTerminalDTO> getAllTerminals() {
        return terminalService.getAllTerminals();
    }

    @DeleteMapping("/{terminalId}")
    public void deleteTerminal(@PathVariable String terminalId) {
        terminalService.deleteTerminal(terminalId);
    }
}

