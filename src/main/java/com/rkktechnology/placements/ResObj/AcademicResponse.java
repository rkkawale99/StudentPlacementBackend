package com.rkktechnology.placements.ResObj;

import java.math.BigDecimal;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AcademicResponse {

    private Long id;

    private String collegeName;

    private String currentYear;

    private BigDecimal sscPercentage;

    private BigDecimal hscPercentage;

    private String linkedinUrl;

    private String githubUrl;

    private String resumeFile;
}