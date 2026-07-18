package com.rkktechnology.placements.Services.ServiceImp;



import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Academics;
import com.rkktechnology.placements.Entity.Job;

import com.rkktechnology.placements.Entity.Student;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationScoreService {

    private final SkillExtractorService extractor;

    public double generateScore(Student student, Job job){

        double score=0;

        score += skillScore(student,job);

        score += cgpaScore(student);

        score += academicsScore(student);

        score += projectScore(student);

        score += certificationScore(student);

        score += backlogScore(student,job);

        score += passingYearScore(student,job);

        return score;
    }

    //skill matcing
    private double skillScore(Student student, Job job){

    Set<String> requiredSkills =
            extractor.extractSkills(job.getDescription());

    if(requiredSkills.isEmpty())
        return 35;

    Set<String> studentSkills =
            student.getStudentSkills()
                    .stream()
                    .map(s->s.getSkill().getSkillName())
                    .collect(Collectors.toSet());

    long matched =
            requiredSkills.stream()
                    .filter(studentSkills::contains)
                    .count();

    return (matched*35.0)/requiredSkills.size();
}

private double cgpaScore(Student student){

    if(student.getCgpa()==null)
        return 0;

    return student.getCgpa().doubleValue()*2;
}
private double academicsScore(Student student){

    Academics academics = student.getAcademics();

    if(academics==null)
        return 0;

    double score=0;

    if(academics.getSscPercentage()!=null)
        score += academics.getSscPercentage().doubleValue()/20;

    if(academics.getHscPercentage()!=null)
        score += academics.getHscPercentage().doubleValue()/20;

    return score;
}
private double projectScore(Student student){

    if(student.getProjects()==null)
        return 0;

    return Math.min(student.getProjects().size()*2,10);
}

private double certificationScore(Student student){

    if(student.getCertifications()==null)
        return 0;

    return Math.min(student.getCertifications().size()*2,10);
}
private double backlogScore(Student student,Job job){

    if(student.getBacklog()==0)
        return 10;

    if(student.getBacklog()<=job.getMaxBacklogs())
        return 5;

    return 0;
}
private double passingYearScore(Student student,Job job){

    if(student.getPassingYear().equals(job.getPassingYear()))
        return 5;

    return 0;
}

}
