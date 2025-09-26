package com.infosys.vehicle_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "ftr_vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserVehicle {

    @Id
    private String vehicleNumber;

    private String vehicleName;

    private Long maxLiftingCapacity;

    private LocalDate retireDate;

    private String vehicleStatus;

    private String harborLocation;

    private String country;
}

