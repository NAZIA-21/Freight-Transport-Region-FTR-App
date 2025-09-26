package com.infosys.terminal_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ftr_terminals")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserTerminal {

    @Id
    private String terminalId;

    private String terminalName;
    private String country;
    private String itemType;
    private String terminalDescription;
    private Long capacity;
    private Long availableCapacity;
    private String status;
    private String harborLocation;
}
