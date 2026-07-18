package com.rkktechnology.placements.Services.ServiceImp;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Skill;
import com.rkktechnology.placements.Exceptions.BadRequestException;
import com.rkktechnology.placements.Mapper.SkillMapper;
import com.rkktechnology.placements.Repository.SkillRepository;
import com.rkktechnology.placements.ResObj.SkillResponse;
import com.rkktechnology.placements.Services.SkillService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SkillServiceImpl implements SkillService {

    private final SkillRepository repository;
    private final SkillMapper mapper;

    @Override
    public SkillResponse addSkill(Skill request) {

        if (request.getSkillName() == null ||
                request.getSkillName().trim().isEmpty()) {

            throw new BadRequestException("Skill name is required");
        }

        if (repository.existsBySkillNameIgnoreCase(request.getSkillName())) {

            throw new BadRequestException("Skill already exists");
        }

        Skill skill = repository.save(request);

        return mapper.getRes(skill);
    }

    @Override
    public List<SkillResponse> getAllSkills() {

        return repository.findAll()
                .stream()
                .map(mapper::getRes)
                .toList();
    }
    @Override
    public SkillResponse getSkillById(Long id) {

        Skill skill = repository.findById(id)
                .orElseThrow(() -> new BadRequestException("Skill not found"));

        return mapper.getRes(skill);
    }

    @Override
    public SkillResponse updateSkill(Long id, Skill request) {

        Skill skill = repository.findById(id)
                .orElseThrow(() -> new BadRequestException("Skill not found"));

        if (request.getSkillName() == null ||
                request.getSkillName().trim().isEmpty()) {

            throw new BadRequestException("Skill name is required");
        }

        if (!skill.getSkillName().equalsIgnoreCase(request.getSkillName())
                && repository.existsBySkillNameIgnoreCase(request.getSkillName())) {

            throw new BadRequestException("Skill already exists");
        }

        skill.setSkillName(request.getSkillName());

        Skill updated = repository.save(skill);

        return mapper.getRes(updated);
    }

    @Override
    public void deleteSkill(Long id) {

        Skill skill = repository.findById(id)
                .orElseThrow(() -> new BadRequestException("Skill not found"));

        repository.delete(skill);
    }

}