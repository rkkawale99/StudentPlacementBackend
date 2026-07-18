package com.rkktechnology.placements.Services.ServiceImp;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.rkktechnology.placements.Entity.Academics;
import com.rkktechnology.placements.Entity.Department;
import com.rkktechnology.placements.Entity.Projects;
import com.rkktechnology.placements.Entity.Student;
import com.rkktechnology.placements.Entity.User;
import com.rkktechnology.placements.Exceptions.BadRequestException;
import com.rkktechnology.placements.Exceptions.ResourceNotFoundException;
import com.rkktechnology.placements.Mapper.StudentMapper;
import com.rkktechnology.placements.Repository.CompanyRepository;
import com.rkktechnology.placements.Repository.DepartmentRepository;
import com.rkktechnology.placements.Repository.InterviewRepository;
import com.rkktechnology.placements.Repository.StudentRepository;
import com.rkktechnology.placements.Repository.UserRepository;
import com.rkktechnology.placements.ResObj.AcademicResponse;
import com.rkktechnology.placements.ResObj.DashboardStudent;
import com.rkktechnology.placements.ResObj.ProjectResponse;
import com.rkktechnology.placements.ResObj.StudentResponse;
import com.rkktechnology.placements.Services.CompanyService;
import com.rkktechnology.placements.Services.InterviewService;
import com.rkktechnology.placements.Services.JobService;
import com.rkktechnology.placements.Services.StudentService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

	private final StudentRepository rep;
	private final DepartmentRepository departmentRepository;
	private final CompanyRepository comRep;
	private final UserRepository UserRep;
	private final StudentMapper mapper;
	private final InterviewRepository intRep;
	private final ModelMapper mapper2;
	private final JobService jobService;
	private final CompanyService companyService;
	private final InterviewService interviewService;


	@Override
	public StudentResponse updateStudent(Student request) {

		String email = null;
		if (request.getUser() != null) {
			email = request.getUser().getEmail();
		} else {
			email = CommonImp.getEmail();
		}

		if (email == null || email.isBlank()) {
			throw new ResourceNotFoundException("Please Register");
		}

		User user = UserRep.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

		Student student = rep.findByUserEmail(email).orElse(null);

		if (request.getCertifications() != null) {

			request.getCertifications().forEach(c -> System.out.println(c.getName()));
		} else {
			System.out.println("lavada");
		}
	System.out.println(student);
	

		// Student does not exist -> create empty profile
		if (student == null) {
			student = new Student();
			student.setUser(user);
		}
		System.out.println(student.getPhone());

		// Validate some Fields
		validateStudent(request);

		// Update only supplied fields
		if (request.getFirstName() != null)
			student.setFirstName(request.getFirstName());

		if (request.getLastName() != null)
			student.setLastName(request.getLastName());

		if (request.getGender() != null)
			student.setGender(request.getGender());

		if (request.getDob() != null)
			student.setDob(request.getDob());

		if (request.getPhone() != null)
			student.setPhone(request.getPhone());

		if (request.getAddress() != null)
			student.setAddress(request.getAddress());

		if (request.getPassingYear() != null)
			student.setPassingYear(request.getPassingYear());

		if (request.getCgpa() != null)
			student.setCgpa(request.getCgpa());

		if (request.getBacklog() != null)
			student.setBacklog(request.getBacklog());
		if (request.getCertifications() != null) {
			student.setCertifications(new ArrayList<>(request.getCertifications()));
		}

		if (request.getResumeUrl() != null)
			student.setResumeUrl(request.getResumeUrl());

		if (request.getPrn() != null)
			student.setPrn(request.getPrn());

		if (request.getRollNo() != null)
			student.setRollNo(request.getRollNo());
		System.out.println("Department " + request.getDepartment());
		System.out.println("Department " + request.getDepartment().getDepartmentName());
		if (request.getDepartment() != null && request.getDepartment().getDepartmentName() != null) {
			Department department = departmentRepository
					.findByDepartmentName(request.getDepartment().getDepartmentName())
					.orElseThrow(() -> new ResourceNotFoundException("Department not found"));

			student.setDepartment(department);
		}

		Academics academics = student.getAcademics();

		if (academics == null) {
			academics = new Academics();
			academics.setStudent(student);
		}

		if (request.getAcademics() != null) {

			Academics req = request.getAcademics();

			if (req.getCollegeName() != null)
				academics.setCollegeName(req.getCollegeName());

			if (req.getCurrentYear() != null)
				academics.setCurrentYear(req.getCurrentYear());

			if (req.getSscPercentage() != null)
				academics.setSscPercentage(req.getSscPercentage());

			if (req.getHscPercentage() != null)
				academics.setHscPercentage(req.getHscPercentage());

			if (req.getLinkedinUrl() != null)
				academics.setLinkedinUrl(req.getLinkedinUrl());

			if (req.getGithubUrl() != null)
				academics.setGithubUrl(req.getGithubUrl());

			if (req.getResumeFile() != null)
				academics.setResumeFile(req.getResumeFile());

			student.setAcademics(academics);
		}
		if (request.getProjects() != null) {

			// Clear existing projects
			if (student.getProjects() == null) {
				student.setProjects(new ArrayList<>());
			} else {
				student.getProjects().clear();
			}

			// Add updated projects
			for (Projects project : request.getProjects()) {

				Projects p = new Projects();

				p.setId(project.getId()); // Existing project if id is present
				p.setTitle(project.getTitle());
				p.setDes(project.getDes());
				p.setGithubUrl(project.getGithubUrl());

				p.setStudent(student);

				student.getProjects().add(p);
			}
		}

		Student saved = rep.save(student);
		StudentResponse response = mapper.getRes(saved);
		if (saved != null) {
			response.setCertifications(saved.getCertifications());
			if (saved.getAcademics() != null) {
				response.setAcademics(mapper2.map(saved.getAcademics(), AcademicResponse.class));
			}
			if (saved.getProjects() != null) {
				response.setProjects(
						saved.getProjects()
								.stream()
								.map(project -> mapper2.map(project, ProjectResponse.class))
								.toList());
			}
		}

		return response;

	}

	@Override
	public StudentResponse getStudentById(Long id) {

		Student student = rep.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found"));

		return mapper.getRes(student);
	}

	@Override
	public Student savephoto(MultipartFile photo)
			throws IOException {

		String email = CommonImp.getEmail();
		System.out.println(email);

		Student student = rep.findByUserEmail(email)
				.orElseThrow(() -> new ResourceNotFoundException("Please Login First"));

		if (photo != null && !photo.isEmpty()) {

			student.setPhoto(photo.getBytes());

			student.setPhotoType(photo.getContentType());

		}

		return rep.save(student);
	}

	@Override
	public List<StudentResponse> getAllStudents() {

		return rep.findAll().stream().map(mapper::getRes).toList();
	}

	@Override
	public void deleteStudent(Long id) {

		Student student = rep.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found"));

		rep.delete(student);
	}

	@Override
	public List<StudentResponse> searchStudents(String keyword) {

		return rep.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(keyword, keyword).stream()
				.map(mapper::getRes).toList();
	}

	private void validateStudent(Student student) {

		if (student.getPhone() != null && !student.getPhone().matches("\\d{10}")) {
			throw new BadRequestException("Phone number must contain exactly 10 digits");
		}

		if (student.getCgpa() != null) {
			if (student.getCgpa().compareTo(BigDecimal.ZERO) < 0
					|| student.getCgpa().compareTo(new BigDecimal("10.00")) > 0) {

				throw new BadRequestException("CGPA must be between 0 and 10");
			}
		}

		if (student.getBacklog() != null && student.getBacklog() < 0) {
			throw new BadRequestException("Backlog cannot be negative");
		}

		if (student.getPassingYear() != null) {
			System.out.println(student.getPassingYear().getClass().getTypeName());
			if (student.getPassingYear() < 2000 || student.getPassingYear() > Year.now().plusYears(5).getValue()) {

				throw new BadRequestException("Invalid Passing Year");
			}
		}
	}

	@Override
	public DashboardStudent getDashboard(){
		String email = CommonImp.getEmail();

		Student s = rep.findByUserEmail(email).orElseThrow(()-> new EntityNotFoundException("Login First"));
		
		List<String> companies = s.getApplications().stream().map(a->a.getJob().getCompany().getCompanyName()).collect(Collectors.toList());
		
		DashboardStudent ds = DashboardStudent.builder()
		.NoOfCom(comRep.count())
		.NoOfApp(s.getApplications().size())
		.NoOfInterviews(intRep.findByApplicationStudentId(s.getId()).stream().count())
		.NoOfOffers(s.getApplications().stream().filter(a-> a.getPlacementResult() != null).count())
		.jobs(jobService.getAllJobs())
		.companies(companies)
		.interviews(interviewService.getInterviewsByStudent(s.getId()))
		.ProfileScore(calculateProfileScore(s))
		.AllCompanies(companyService.getAllCompanies())
		.build();
		return ds;
	}

private Integer calculateProfileScore(Student s) {

    int score = 0;

    // Basic Details (50)

    if (s.getFirstName() != null && !s.getFirstName().isBlank())
        score += 5;

    if (s.getLastName() != null && !s.getLastName().isBlank())
        score += 5;

    if (s.getPrn() != null && !s.getPrn().isBlank())
        score += 5;

    if (s.getRollNo() != null && !s.getRollNo().isBlank())
        score += 5;

    if (s.getGender() != null)
        score += 5;

    if (s.getDob() != null)
        score += 5;

    if (s.getPhone() != null && !s.getPhone().isBlank())
        score += 5;

    if (s.getAddress() != null && !s.getAddress().isBlank())
        score += 5;

    if (s.getDepartment() != null)
        score += 5;

    if (s.getPassingYear() != null)
        score += 5;

    // Academic

    if (s.getCgpa() != null)
        score += 5;

    if (s.getAcademics() != null)
        score += 10;

    // Resume

    if (s.getResumeUrl() != null && !s.getResumeUrl().isBlank())
        score += 10;

    // Photo

    if (s.getPhoto() != null && s.getPhoto().length > 0)
        score += 5;

    // Skills

    if (s.getStudentSkills() != null && !s.getStudentSkills().isEmpty())
        score += 10;

    // Projects

    if (s.getProjects() != null && !s.getProjects().isEmpty())
        score += 10;

    // Certifications

    if (s.getCertifications() != null && !s.getCertifications().isEmpty())
        score += 5;

    return Math.min(score, 100);
}

	@Override
	public StudentResponse getStudent() {
		String email = CommonImp.getEmail();
		Student student = rep.findByUserEmail(email).orElseThrow(() -> new BadRequestException("Email not valid"));
		return mapper.getRes(student);

	}

}