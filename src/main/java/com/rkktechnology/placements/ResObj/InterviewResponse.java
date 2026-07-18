
package com.rkktechnology.placements.ResObj;
import lombok.*;
import java.time.LocalDate;

import com.rkktechnology.placements.Entity.ApplicationStatus;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class InterviewResponse {
    private Long id;
    private Long applicationId;
    private LocalDate interviewDate;
    private String jobRole;
    private String fullName;
    private String mode;
    private String meetingLink;
    private String venue;
    private String round;
    private ApplicationStatus appStatus;
    private String status;

}
