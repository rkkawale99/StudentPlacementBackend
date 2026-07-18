package com.rkktechnology.placements.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relationship with User table
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(unique = true, length = 20)
    private String prn;

    @Column(name = "roll_no", unique = true)
    private String rollNo;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(length = 10)
    private String gender;

    private LocalDate dob;

    @Column(length = 15)
    private String phone;

    @Column(columnDefinition = "TEXT")
    private String address;

    // Relationship with Department
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;
    
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Application> applications;
    
    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<StudentSkill> studentSkills;

    @Column(name = "passing_year")
    private Integer passingYear;

    @Column(precision = 4, scale = 2)
    private BigDecimal cgpa;

    private Integer backlog;

    @Column(name = "resume_url")
    private String resumeUrl;
    
    @OneToOne(mappedBy = "student", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private Academics academics;
    
   @OneToMany(
    mappedBy = "student",
    cascade = CascadeType.ALL,
    orphanRemoval = true,
    fetch = FetchType.LAZY
)
private List<Projects> projects = new ArrayList<>();
    
    @ElementCollection
    @CollectionTable(
        name = "student_certifications",
        joinColumns = @JoinColumn(name = "student_id")
    )
    private List<Certification> certifications =  new ArrayList<>();
    

    @Column(name = "photo", columnDefinition = "BYTEA")
    private byte[] photo;

      private String photoType;
}