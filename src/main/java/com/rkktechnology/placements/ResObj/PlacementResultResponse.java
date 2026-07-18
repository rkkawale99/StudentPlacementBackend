
package com.rkktechnology.placements.ResObj;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PlacementResultResponse {
    private Long id;
    private Long applicationId;
    private String studentName;
    private String companyName;
    private String jobRole;
    private String offerLetter;
    private LocalDate joiningDate;
    private BigDecimal salary;
}
