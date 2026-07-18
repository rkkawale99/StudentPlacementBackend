package com.rkktechnology.placements.Entity;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "academics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Academics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false, unique = true)
    @JsonBackReference
    private Student student;

    @Column(name = "ssc_percentage", precision = 5, scale = 2)
    private BigDecimal sscPercentage;

    @Column(name = "hsc_percentage", precision = 5, scale = 2)
    private BigDecimal hscPercentage;

    @Column(name = "current_year", length = 30)
    private String currentYear;

    @Column(name = "college_name")
    private String collegeName;

    @Column(name = "resume_file")
    private String resumeFile;

    @Column(name = "linkedin_url")
    private String linkedinUrl;

    @Column(name = "github_url")
    private String githubUrl;
}