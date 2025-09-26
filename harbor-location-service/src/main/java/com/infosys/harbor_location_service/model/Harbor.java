package com.infosys.harbor_location_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "ftr_harbor")
public class Harbor {

    @Id
    private String country;

    private String availableHarborLocations;
}

