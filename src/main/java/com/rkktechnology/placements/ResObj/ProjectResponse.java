package com.rkktechnology.placements.ResObj;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectResponse {

    private Long id;

    private Long studentId;

    private String title;

    private String des;

    private String githubUrl;

}