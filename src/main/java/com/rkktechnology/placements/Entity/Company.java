package com.rkktechnology.placements.Entity;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "companies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Company login account
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "company_name", nullable = false, unique = true)
    private String companyName;

  
    private String description;

    @Column(unique = true)
    private String email;

    private String phone;

    private String website;

    private String industry;

    // Number of employees
    private Integer size;

    // Year founded
    private Integer founded;

    // e.g. Pune, Maharashtra
    private String headOffice;

    private String address;

    private String hrName;

    private String hrEmail;

    private String hrPhone;

    // Logo URL or file path
     @Column(name = "logo", columnDefinition = "BYTEA")
    private byte[] logo;

    private String photoType;

    // Brochure filename or URL
    private String brochure;

    @ElementCollection
    @CollectionTable(
            name = "company_benefits",
            joinColumns = @JoinColumn(name = "company_id")
    )
    @Column(name = "benefit")
    private List<String> benefits;

    @ElementCollection
    @CollectionTable(
            name = "company_locations",
            joinColumns = @JoinColumn(name = "company_id")
    )
    @Column(name = "location")
    private List<String> locations;

    @OneToMany(
            mappedBy = "company",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Job> jobs;
}