package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.Entity.Announcement;
import com.rkktechnology.placements.ResObj.AnnouncementResponse;

public interface AnnouncementService {

    AnnouncementResponse createAnnouncement(Announcement request);

    List<AnnouncementResponse> getAllAnnouncements();

    void deleteAnnouncement(Long id);
}
