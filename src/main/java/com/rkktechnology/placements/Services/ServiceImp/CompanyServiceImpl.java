package com.rkktechnology.placements.Services.ServiceImp;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.rkktechnology.placements.Entity.Company;
import com.rkktechnology.placements.Entity.User;
import com.rkktechnology.placements.Exceptions.ResourceNotFoundException;
import com.rkktechnology.placements.Mapper.CompanyMapper;
import com.rkktechnology.placements.Repository.CompanyRepository;
import com.rkktechnology.placements.Repository.UserRepository;
import com.rkktechnology.placements.ResObj.CompanyResponse;
import com.rkktechnology.placements.ResObj.DashboardCompany;
import com.rkktechnology.placements.ResObj.JobResponse;
import com.rkktechnology.placements.Services.ApplicationService;
import com.rkktechnology.placements.Services.CompanyService;
import com.rkktechnology.placements.Services.InterviewService;
import com.rkktechnology.placements.Services.JobService;
import com.rkktechnology.placements.Services.PlacementResultService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

	private final CompanyRepository companyRepository;
	private final CompanyMapper mapper;
	private final UserRepository UserRep;
	private final JobService jobService;
	private final ApplicationService appService;
	private final InterviewService intService;
	private final PlacementResultService placeService;


	@Override
	public CompanyResponse updateCompany(Company request) {

		
		String email = null;
		if (request.getUser() != null) {
			email = request.getUser().getEmail();
		}else{
			email = CommonImp.getEmail();
		}

		if (email == null || email.isBlank()) {
			throw new ResourceNotFoundException("Please Register");
		}	

		User user = UserRep.findByEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));

		Company company = companyRepository.findByUserEmail(email).orElse(null);

		// Create company if it doesn't exist
		if (company == null) {
			company = new Company();
			company.setUser(user);
			company.setEmail(email);
		}

		if (request.getCompanyName() != null)
			company.setCompanyName(request.getCompanyName());

		if (request.getDescription() != null)
			company.setDescription(request.getDescription());

		if (request.getWebsite() != null)
			company.setWebsite(request.getWebsite());

		if (request.getPhone() != null)
			company.setPhone(request.getPhone());

		if (request.getIndustry() != null)
			company.setIndustry(request.getIndustry());

		if (request.getSize() != null)
			company.setSize(request.getSize());

		if (request.getFounded() != null)
			company.setFounded(request.getFounded());

		if (request.getHeadOffice() != null)
			company.setHeadOffice(request.getHeadOffice());

		if (request.getAddress() != null)
			company.setAddress(request.getAddress());

		if (request.getHrName() != null)
			company.setHrName(request.getHrName());

		if (request.getHrEmail() != null)
			company.setHrEmail(request.getHrEmail());

		if (request.getHrPhone() != null)
			company.setHrPhone(request.getHrPhone());

		if (request.getBrochure() != null)
			company.setBrochure(request.getBrochure());

		if (request.getBenefits() != null)
			company.setBenefits(request.getBenefits());

		if (request.getLocations() != null)
			company.setLocations(request.getLocations());

		Company saved = companyRepository.save(company);

		return mapper.getRes(saved);
	}

	@Override
	public CompanyResponse getCompanyById() {
		String email = CommonImp.getEmail();
		Company c = companyRepository.findByUserEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("Please Create User"));

		return mapper.getRes(c);
	}

	@Override
	public List<CompanyResponse> getAllCompanies() {

		return companyRepository.findAll().stream().map(company -> mapper.getRes(company)).collect(Collectors.toList());
	}

	@Override
	public void deleteCompany(Long id) {

		Company company = companyRepository.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("Company not found"));

		companyRepository.delete(company);
	}

	@Override
	public Company savephoto(MultipartFile photo)
			throws IOException {

		String email = CommonImp.getEmail();
		System.out.println(email);

		Company company = companyRepository.findByUserEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("Please Login First"));

		if (photo != null && !photo.isEmpty()) {

			company.setLogo(photo.getBytes());

			company.setPhotoType(photo.getContentType());

		}

		return companyRepository.save(company);
	}

	@Override
	public DashboardCompany getDashboard(){
		String email = CommonImp.getEmail();
		Company c = companyRepository.findByUserEmail(email).get();
		List<JobResponse> jobs = jobService.getJobsByCompany();
		
		long selected = c.getJobs().stream().map(j-> j.getApplications().stream().filter(a->a.getPlacementResult() != null)).count();
		
		DashboardCompany dc = DashboardCompany.builder()
		.NoOfDrives(jobs.size())
		.jobs(jobs)
		.NoOfApp(appService.getApplicationsByCompany().size())
		.NoOfInterviews(intService.getInterviewsByCompany().size())
		.NoOfSelected(selected)
		.build();
		return dc;
	}

}