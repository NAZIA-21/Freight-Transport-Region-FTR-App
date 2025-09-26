package com.infosys.terminal_service.dto;

import jakarta.validation.constraints.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserTerminalDTO {

    @NotBlank(message = "Terminal ID is required")
    private String terminalId;

    @NotBlank(message = "Terminal name is required")
    private String terminalName;

    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "Item type is required")
    private String itemType;

    @NotBlank(message = "Terminal description is required")
    private String terminalDescription;

    @NotNull(message = "Capacity is required")
    @Positive(message = "Capacity must be a positive number")
    private Long capacity;

    @NotNull(message = "Available capacity is required")
    @Min(value = 0, message = "Available capacity cannot be negative")
    private Long availableCapacity;

    @NotBlank(message = "Status is required")
    private String status;

    @NotBlank(message = "Harbor location is required")
    private String harborLocation;
}
