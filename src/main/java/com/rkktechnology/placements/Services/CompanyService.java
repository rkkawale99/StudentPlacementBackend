package com.rkktechnology.placements.Services;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.rkktechnology.placements.Entity.Company;
import com.rkktechnology.placements.ResObj.CompanyResponse;
import com.rkktechnology.placements.ResObj.DashboardCompany;

public interface CompanyService {

  

    CompanyResponse updateCompany(Company request);

    CompanyResponse getCompanyById();

    List<CompanyResponse> getAllCompanies();

    void deleteCompany(Long id);

    DashboardCompany getDashboard();

    Company savephoto(MultipartFile photo)
			throws IOException;
}
