package com.rkktechnology.placements.Controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.rkktechnology.placements.Entity.Company;
import com.rkktechnology.placements.ResObj.CompanyResponse;
import com.rkktechnology.placements.ResObj.DashboardCompany;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.CompanyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    @GetMapping
    public ResponseEntity<SuccessResponse<List<CompanyResponse>>> getAll() {

        List<CompanyResponse> companies = companyService.getAllCompanies();

        return ResponseEntity.ok(
                SuccessResponse.<List<CompanyResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Companies fetched successfully")
                        .data(companies)
                        .build()
        );
    }

    @GetMapping("/get")
    public ResponseEntity<SuccessResponse<CompanyResponse>> getById() {

        CompanyResponse company = companyService.getCompanyById();

        return ResponseEntity.ok(
                SuccessResponse.<CompanyResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Company fetched successfully")
                        .data(company)
                        .build()
        );
    }

      @GetMapping("/dashboard")
    public ResponseEntity<SuccessResponse<DashboardCompany>> getDashboard() {

         DashboardCompany company = companyService.getDashboard();

        return ResponseEntity.ok(
                SuccessResponse.<DashboardCompany>builder()
                        .status(HttpStatus.OK.value())
                        .message("Dashboard fetched successfully")
                        .data(company)
                        .build()
        );
    }



    @PostMapping("/update")
    public ResponseEntity<SuccessResponse<CompanyResponse>> update(
            @RequestBody Company request) {

        CompanyResponse company = companyService.updateCompany(request);

        return ResponseEntity.ok(
                SuccessResponse.<CompanyResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Company updated successfully")
                        .data(company)
                        .build()
        );
    }

         @GetMapping("/get/photo")
    public ResponseEntity<byte[]> getPhoto() {

        CompanyResponse company = companyService.getCompanyById();
        MediaType mediaType = MediaType.APPLICATION_OCTET_STREAM;

if (company.getPhotoType() != null && !company.getPhotoType().isBlank()) {
    mediaType = MediaType.parseMediaType(company.getPhotoType());
}

        return ResponseEntity.ok()
                .contentType(mediaType)
                .body(company.getLogo());
        
    }

       @PostMapping(value="/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Company> upload(
            @RequestParam MultipartFile photo)

            throws IOException{

        Company company =
                companyService.savephoto(photo);

        return ResponseEntity.ok(company);
            }

    @DeleteMapping("/{id}")
    public ResponseEntity<SuccessResponse<String>> delete(@PathVariable Long id) {

        companyService.deleteCompany(id);

        return ResponseEntity.ok(
                SuccessResponse.<String>builder()
                        .status(HttpStatus.OK.value())
                        .message("Company deleted successfully")
                        .data("Company deleted successfully")
                        .build()
        );
    }
}