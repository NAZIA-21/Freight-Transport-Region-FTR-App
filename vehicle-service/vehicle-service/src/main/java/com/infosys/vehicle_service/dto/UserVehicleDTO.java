package com.infosys.vehicle_service.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserVehicleDTO {

    @NotBlank(message = "Vehicle number is required")
    private String vehicleNumber;

    @NotBlank(message = "Vehicle name is required")
    private String vehicleName;

    @NotNull(message = "Max lifting capacity is required")
    @Positive(message = "Max lifting capacity must be positive")
    private Long maxLiftingCapacity;

    @NotNull(message = "Retire date is required")
    private LocalDate retireDate;

    @NotBlank(message = "Vehicle status is required")
    private String vehicleStatus;

    @NotBlank(message = "Harbor location is required")
    private String harborLocation;

    @NotBlank(message = "Country is required")
    private String country;
}

