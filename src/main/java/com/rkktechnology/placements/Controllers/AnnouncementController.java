package com.rkktechnology.placements.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.Announcement;
import com.rkktechnology.placements.ResObj.AnnouncementResponse;
import com.rkktechnology.placements.Services.AnnouncementService;

import java.util.List;

@RestController
@RequestMapping("/api/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final AnnouncementService announcementService;

    @GetMapping
    public List<AnnouncementResponse> getAll(){
        return null;
    }

    @GetMapping("/{id}")
    public AnnouncementResponse getById(@PathVariable Long id){
        return null;
    }

    @PostMapping
    public AnnouncementResponse create(@RequestBody Announcement request){
        return null;
    }

    @PutMapping("/{id}")
    public AnnouncementResponse update(@PathVariable Long id,@RequestBody Announcement request){
        return null;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
    }
}
