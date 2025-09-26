package com.infosys.terminal_service.service;


import com.infosys.terminal_service.dto.UserTerminalDTO;

import java.util.List;

public interface UserTerminalService {

    UserTerminalDTO createTerminal(UserTerminalDTO dto);

    List<UserTerminalDTO> getAllTerminals();

    UserTerminalDTO getTerminalById(String terminalId);

    void deleteTerminal(String terminalId);
}

