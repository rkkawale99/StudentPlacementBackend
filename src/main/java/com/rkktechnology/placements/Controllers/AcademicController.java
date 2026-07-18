//package com.rkktechnology.placements.Controllers;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.*;
//
//import com.rkktechnology.placements.Entities.Academic;
//import com.rkktechnology.placements.ResObj.AcademicResponse;
//import com.rkktechnology.placements.Services.AcademicService;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/academics")
//@RequiredArgsConstructor
//public class AcademicController {
//
//    private final AcademicService academicService;
//
//    @GetMapping
//    public List<AcademicResponse> getAll(){
//        return null;
//    }
//
//    @GetMapping("/{id}")
//    public AcademicResponse getById(@PathVariable Long id){
//        return null;
//    }
//
//    @PostMapping
//    public AcademicResponse create(@RequestBody Academic request){
//        return null;
//    }
//
//    @PutMapping("/{id}")
//    public AcademicResponse update(@PathVariable Long id,@RequestBody Academic request){
//        return null;
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Long id){
//    }
//}
