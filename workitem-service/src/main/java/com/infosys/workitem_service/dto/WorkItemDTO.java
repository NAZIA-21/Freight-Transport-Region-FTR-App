package com.infosys.workitem_service.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WorkItemDTO {

    @NotBlank
    private String workitemId;

    @NotNull
    private Long userId;

    @NotBlank
    private String itemName;

    @NotBlank
    private String itemType;

    @NotBlank
    private String itemDescription;

    @NotBlank
    private String messageToRecipient;

    @NotBlank
    private String quantity;

    @NotBlank
    private String sourceCountry;

    @NotBlank
    private String destinationCountry;

    @NotBlank
    private String originHarborLocation;

    @NotBlank
    private String selectedHarborLocation;

    @NotNull
    private LocalDate shippingDate;

    @NotNull
    private Long amount;
}

