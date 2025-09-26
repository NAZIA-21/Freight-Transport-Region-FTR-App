package com.infosys.terminal_service.service.impl;

import com.infosys.terminal_service.dto.UserTerminalDTO;
import com.infosys.terminal_service.model.UserTerminal;
import com.infosys.terminal_service.repository.UserTerminalRepository;
import com.infosys.terminal_service.service.UserTerminalService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserTerminalServiceImpl implements UserTerminalService {

    @Autowired
    private UserTerminalRepository terminalRepository;

    @Override
    public UserTerminalDTO createTerminal(UserTerminalDTO dto) {
        UserTerminal terminal = new UserTerminal();
        BeanUtils.copyProperties(dto, terminal);
        terminalRepository.save(terminal);
        return toDTO(terminal);
    }

    @Override
    public List<UserTerminalDTO> getAllTerminals() {
        return terminalRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserTerminalDTO getTerminalById(String terminalId) {
        UserTerminal terminal = terminalRepository.findById(terminalId)
                .orElseThrow(() -> new IllegalArgumentException("Terminal not found: " + terminalId));
        return toDTO(terminal);
    }

    @Override
    public void deleteTerminal(String terminalId) {
        if (!terminalRepository.existsById(terminalId)) {
            throw new IllegalArgumentException("Terminal not found: " + terminalId);
        }
        terminalRepository.deleteById(terminalId);
    }

    private UserTerminalDTO toDTO(UserTerminal terminal) {
        UserTerminalDTO dto = new UserTerminalDTO();
        BeanUtils.copyProperties(terminal, dto);
        return dto;
    }
}
