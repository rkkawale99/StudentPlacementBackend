package com.rkktechnology.placements.ResObj;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

@Data
public class OfferLetterRequest {

    private Long applicationId;
    private String studentName;
    private String companyName;
    private LocalDate joiningDate;
    private BigDecimal salary;

    private String pdf;       // Base64 PDF
    private String fileName;
}
