
package com.rkktechnology.placements.ResObj;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

import com.rkktechnology.placements.Entity.Certification;
import com.rkktechnology.placements.Entity.Department;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class StudentResponse {

    private Long id;
    private UserResponse user;
    private String prn;
    private String rollNo;
    private String firstName;
    private String lastName;
    private String gender;
    private String phone;
    private String email;
    private DepartmentResponse department;
    private Integer passingYear;
    private BigDecimal cgpa;
    private Integer backlog;
    private String resumeUrl;
    private byte[] photo;
    private String photoType;

    private AcademicResponse academics;

    private List<ProjectResponse> projects;
    private List<SkillResponse> skills;
     private List<Certification> certifications;
}
