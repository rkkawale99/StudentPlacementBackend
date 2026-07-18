package com.rkktechnology.placements.Services.ServiceImp;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Skill;
import com.rkktechnology.placements.Entity.Student;
import com.rkktechnology.placements.Entity.StudentSkill;
import com.rkktechnology.placements.Exceptions.BadRequestException;
import com.rkktechnology.placements.Exceptions.ResourceNotFoundException;
import com.rkktechnology.placements.Mapper.StudentSkillMapper;
import com.rkktechnology.placements.Repository.SkillRepository;
import com.rkktechnology.placements.Repository.StudentRepository;
import com.rkktechnology.placements.Repository.StudentSkillRepository;
import com.rkktechnology.placements.ResObj.StudentSkillResponse;
import com.rkktechnology.placements.Services.StudentSkillService;

import lombok.RequiredArgsConstructor;




@Service
@RequiredArgsConstructor
public class StudentSkillServiceImpl implements StudentSkillService {

    private final StudentRepository studentRepository;
    private final SkillRepository skillRepository;
    private final StudentSkillRepository studentSkillRepository;
    private final StudentSkillMapper mapper;

    @Override
public StudentSkillResponse assignSkill(String name) {
    System.out.println("name" + name);

    if (name == null || name.trim().isEmpty()) {
        throw new BadRequestException("Skill name is required");
    }

    String skillName = name.trim();
    System.out.println(skillName);

    Student student = studentRepository.findByUserEmail(CommonImp.getEmail())
            .orElseThrow(() ->
                    new ResourceNotFoundException("Student not found"));

    // Find existing skill or create a new one
    Skill skill = skillRepository.findBySkillNameIgnoreCase(skillName)
            .orElseGet(() -> {
                Skill newSkill = new Skill();
                newSkill.setSkillName(skillName);
                return skillRepository.save(newSkill);
            });

            System.out.println(skill.getSkillName());

    // Prevent duplicate assignment
    if (studentSkillRepository.existsByStudentIdAndSkillId(student.getId(), skill.getId())) {
        throw new BadRequestException("Skill already assigned");
    }

    StudentSkill studentSkill = new StudentSkill();
    studentSkill.setStudent(student);
    studentSkill.setSkill(skill);

    studentSkill = studentSkillRepository.save(studentSkill);

     return StudentSkillResponse.builder()
            .skillId(skill.getId())
            .skillName(skill.getSkillName())
            .build();

}

    @Override
public void removeSkill(Long skillId) {
    System.out.println(skillId);

    Student student = studentRepository.findByUserEmail(CommonImp.getEmail())
            .orElseThrow(() ->
                    new ResourceNotFoundException("Student not found"));


       StudentSkill s = studentSkillRepository.findById(skillId).orElseThrow(()-> new ResourceNotFoundException("Skill Not present"));
     
       StudentSkill studentSkill = studentSkillRepository
            .findByStudentIdAndSkillId(student.getId(), s.getSkill().getId())
            .orElseThrow(() ->
                    new ResourceNotFoundException("Skill is not assigned"));

    studentSkillRepository.delete(studentSkill);
}

 

    @Override
    public List<StudentSkillResponse> getStudentSkills(Long studentId) {

        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found");
        }

        return studentSkillRepository.findByStudentId(studentId)
                .stream()
                .map(j->{
                	StudentSkillResponse res = StudentSkillResponse.builder()
                			.skillId(j.getSkill().getId())
                			.skillName(j.getSkill().getSkillName())
                			.build();
                	return res;
                })
                .toList();
    }
}