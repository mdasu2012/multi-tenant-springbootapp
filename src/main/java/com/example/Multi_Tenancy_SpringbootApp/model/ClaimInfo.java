package com.example.Multi_Tenancy_SpringbootApp.model;

import jakarta.persistence.*;
import lombok.*;


@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "claim")
public class ClaimInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String claimId;
    private String status;

}
