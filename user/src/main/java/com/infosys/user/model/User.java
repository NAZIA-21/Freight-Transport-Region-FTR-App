package com.infosys.user.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ftr_user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "first_name", length = 30)
    private String firstName;

    @Column(name = "last_name", length = 30)
    private String lastName;

    @Column(name = "email_id", length = 30)
    private String emailId;

    @Column(name = "mobile_number")
    private Long mobileNumber;

    @Column(name = "password", length = 30)
    private String password;

    @Column(name = "nationality", length = 30)
    private String nationality;

    @Column(name = "passport_number", length = 30)
    private String passportNumber;

    @Column(name = "permanent_address", length = 200)
    private String permanentAddress;

    @Column(name = "office_address", length = 200)
    private String officeAddress;

    @Column(name = "personal_identification_number")
    private Long personalIdentificationNumber;
}
