package com.rkktechnology.placements.Services;

import java.util.List;

import com.rkktechnology.placements.Entity.PlacementResult;
import com.rkktechnology.placements.ResObj.OfferLetterRequest;
import com.rkktechnology.placements.ResObj.PlacementResultResponse;

public interface PlacementResultService {

    PlacementResultResponse savePlacementResult(PlacementResult request);

    PlacementResultResponse getPlacementResult(Long applicationId);

    List<PlacementResultResponse> getPlacedStudents();
    
    PlacementResultResponse updatePlacementResult(Long id, PlacementResult request);

    void deletePlacementResult(Long id);

    public void sendOfferLetter(OfferLetterRequest req) throws Exception;
}
