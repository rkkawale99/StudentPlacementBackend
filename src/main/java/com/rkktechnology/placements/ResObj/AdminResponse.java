package com.rkktechnology.placements.ResObj;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminResponse {

    private Long adminId;

    private Long userId;

    private String email;

    private String fullName;

    private String designation;

    private String mobile;

    private Long departmentId;

    private String departmentName;

    private Boolean active;
}