package com.rkktechnology.placements.Services.ServiceImp;

import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import com.rkktechnology.placements.Entity.Application;
import com.rkktechnology.placements.Entity.ApplicationStatus;
import com.rkktechnology.placements.Entity.Job;
import com.rkktechnology.placements.Entity.PlacementResult;
import com.rkktechnology.placements.Mapper.PlacementResultMapper;
import com.rkktechnology.placements.Repository.ApplicationRepository;
import com.rkktechnology.placements.Repository.JobDriveRepository;
import com.rkktechnology.placements.Repository.PlacementResultRepository;
import com.rkktechnology.placements.ResObj.OfferLetterRequest;
import com.rkktechnology.placements.ResObj.PlacementResultResponse;
import com.rkktechnology.placements.Services.PlacementResultService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlacementResultServiceImpl implements PlacementResultService {

    private final PlacementResultRepository placementResultRepository;
    private final ApplicationRepository applicationRepository;
    private final JobDriveRepository jobRep;
    private final PlacementResultMapper mapper;
    private JavaMailSender mailSender;
    

    @Override
    public PlacementResultResponse savePlacementResult(PlacementResult request) {

        Long applicationId = request.getApplication().getId();
        Long jobid = request.getJob().getId();

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new RuntimeException("Application not found"));

        Job job = jobRep.findById(jobid).orElseThrow(() -> new RuntimeException("Job not found"));

        request.setApplication(application);
        request.setJob(job);

        // Update application status
        application.setStatus(ApplicationStatus.CONFIRM);
        applicationRepository.save(application);

        PlacementResult saved = placementResultRepository.save(request);

        return mapper.getRes(saved);
    }

    //get placement result by application id
    @Override
    public PlacementResultResponse getPlacementResult(Long applicationId) {

        PlacementResult result = placementResultRepository
                .findByApplicationId(applicationId)
                .orElseThrow(() -> new RuntimeException("Placement result not found"));

        return mapper.getRes(result);
    }

    @Override
    public List<PlacementResultResponse> getPlacedStudents() {

        return placementResultRepository.findAll()
                .stream()
                .map(r->mapper.getRes(r))
                .collect(Collectors.toList());
    }

    

   
    
    @Override
    public PlacementResultResponse updatePlacementResult(Long id, PlacementResult request) {

        PlacementResult placement = placementResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Placement Result not found"));

        placement.setOfferLetter(request.getOfferLetter());
        placement.setJoiningDate(request.getJoiningDate());
       

        PlacementResult updated = placementResultRepository.save(placement);

        return mapper.getRes(updated);
    }

    @Override
    public void deletePlacementResult(Long id) {

        PlacementResult placement = placementResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Placement Result not found"));

        // Optional: reset application status
        Application application = placement.getApplication();
        application.setStatus(ApplicationStatus.APPLIED);
        applicationRepository.save(application);

        placementResultRepository.delete(placement);
    }

    @Override
    public void sendOfferLetter(OfferLetterRequest req) throws Exception {

         Application application = applicationRepository.findById(req.getApplicationId())
                .orElseThrow(() -> new RuntimeException("Application not found"));

    MimeMessage message = mailSender.createMimeMessage();
    MimeMessageHelper helper =
            new MimeMessageHelper(message, true);

   
    helper.setTo(application.getStudent().getUser().getEmail());
    helper.setSubject("Offer Letter");

    helper.setText("Congratulations! Please find your offer letter attached.");

    byte[] pdfBytes =
            Base64.getDecoder().decode(req.getPdf());

    helper.addAttachment(
            req.getFileName(),
            new ByteArrayResource(pdfBytes)
    );

    mailSender.send(message);
}
}