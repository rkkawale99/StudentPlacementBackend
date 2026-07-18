
package com.rkktechnology.placements.ResObj;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class JobResponse {
    private Long id;
    private String companyName;
    private String jobRole;
    private String description;
    private BigDecimal salaryPackage;
    private String location;
    private BigDecimal minCgpa;
    private Integer maxBacklogs;
    private Integer passingYear;
    private Integer vacancies;
    private LocalDate registrationDeadline;
    private LocalDate interviewDate;
    private String status;
}
