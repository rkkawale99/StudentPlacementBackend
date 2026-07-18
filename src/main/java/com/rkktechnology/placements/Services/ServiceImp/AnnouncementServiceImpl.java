package com.rkktechnology.placements.Services.ServiceImp;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rkktechnology.placements.Entity.Announcement;
import com.rkktechnology.placements.Repository.AnnouncementRepository;
import com.rkktechnology.placements.ResObj.AnnouncementResponse;
import com.rkktechnology.placements.Services.AnnouncementService;


@Service
@RequiredArgsConstructor
public class AnnouncementServiceImpl implements AnnouncementService {

    @Autowired
    AnnouncementRepository rep;


    @Override
    public AnnouncementResponse createAnnouncement(Announcement request){ return null; }

    @Override
    public List<AnnouncementResponse> getAllAnnouncements(){ return java.util.Collections.emptyList(); }

    @Override
    public void deleteAnnouncement(Long id){}

}
