package com.infosys.terminal_service.repository;

import com.infosys.terminal_service.model.UserTerminal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserTerminalRepository extends JpaRepository<UserTerminal, String> {

}

