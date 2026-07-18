package com.rkktechnology.placements.Entity;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many jobs can belong to one company
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;
    
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Application> applications;

    @Column(name = "job_role", nullable = false)
    private String jobRole;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "package", precision = 10, scale = 2)
    private BigDecimal salaryPackage;

    private String location;

    private Integer vacancies;

    @Column(name = "min_cgpa", precision = 4, scale = 2)
    private BigDecimal minCgpa;

    @Column(name = "max_backlogs")
    private Integer maxBacklogs;

    @Column(name = "passing_year")
    private Integer passingYear;

    @Column(name = "registration_deadline")
    private LocalDate registrationDeadline;

    @Column(name = "interview_date")
    private LocalDate interviewDate;

     @OneToOne(mappedBy = "job", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private PlacementResult placementResult;

    private String status;
}
