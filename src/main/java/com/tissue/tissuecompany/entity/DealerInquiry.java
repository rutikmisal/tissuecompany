package com.tissue.tissuecompany.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class DealerInquiry {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String businessType;

    @Column(nullable = false)
    private String monthlyRequirement;

    @Column(nullable = false)
    private String contactNumber;
}
