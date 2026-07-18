package com.rkktechnology.placements.Services;

import com.rkktechnology.placements.Entity.Academics;
import com.rkktechnology.placements.ResObj.AcademicResponse;

public interface AcademicService {

    AcademicResponse saveAcademic(Academics request);

    AcademicResponse getAcademicByStudent(Long studentId);
}
