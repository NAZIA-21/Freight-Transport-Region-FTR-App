package com.infosys.harbor_location_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HarborDTO {

    @NotBlank
    private String country;

    @NotBlank
    private String availableHarborLocations;
}

