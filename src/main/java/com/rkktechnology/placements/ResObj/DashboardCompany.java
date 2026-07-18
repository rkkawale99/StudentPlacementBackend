package com.rkktechnology.placements.ResObj;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardCompany {

    private Integer NoOfDrives;
    private Integer NoOfApp;
    private Integer NoOfInterviews;
    private Long NoOfSelected;
    List<JobResponse> jobs;
    
}
