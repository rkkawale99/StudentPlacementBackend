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
public class DashboardStudent {
    private Long NoOfCom;
    private Integer NoOfApp;
    private Long NoOfInterviews;
    private Long NoOfOffers;
    private List<JobResponse> jobs;
    private List<String> companies;
    private List<InterviewResponse> interviews;
    private Integer ProfileScore;
    private List<CompanyResponse> AllCompanies;
}
