
package com.rkktechnology.placements.ResObj;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ApplicationResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private double score;
    private String companyName;
    private BigDecimal cgpa;
    private Long jobId;
    private String location;
    private String des;
    private BigDecimal salaryPackage;
    private String jobRole;
    private LocalDateTime appliedDate;
    private String status;
}
