package com.infosys.workitem_service.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table(name = "ftr_workitems")
public class WorkItem {

    @Id
    private String workitemId;

    private Long userId;

    private String itemName;

    private String itemType;

    private String itemDescription;

    private String messageToRecipient;

    private String quantity;

    private String sourceCountry;

    private String destinationCountry;

    private String originHarborLocation;

    private String selectedHarborLocation;

    private LocalDate shippingDate;

    private Long amount;
}
