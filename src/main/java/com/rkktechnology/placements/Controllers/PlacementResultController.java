package com.rkktechnology.placements.Controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.rkktechnology.placements.Entity.PlacementResult;
import com.rkktechnology.placements.ResObj.OfferLetterRequest;
import com.rkktechnology.placements.ResObj.PlacementResultResponse;
import com.rkktechnology.placements.Response.SuccessResponse;
import com.rkktechnology.placements.Services.PlacementResultService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/placement-results")
@RequiredArgsConstructor
public class PlacementResultController {

    private final PlacementResultService placementResultService;

    @GetMapping
    public ResponseEntity<SuccessResponse<List<PlacementResultResponse>>> getAll() {

        List<PlacementResultResponse> results = placementResultService.getPlacedStudents();

        SuccessResponse<List<PlacementResultResponse>> res =
                SuccessResponse.<List<PlacementResultResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message("Placement Results fetched successfully")
                        .data(results)
                        .build();

        return ResponseEntity.ok(res);
    }

    @GetMapping("/{applicationId}")
    public ResponseEntity<SuccessResponse<PlacementResultResponse>> getById(
            @PathVariable Long applicationId) {

        PlacementResultResponse result =
                placementResultService.getPlacementResult(applicationId);

        SuccessResponse<PlacementResultResponse> res =
                SuccessResponse.<PlacementResultResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Placement Result fetched successfully")
                        .data(result)
                        .build();

        return ResponseEntity.ok(res);
    }

    @PostMapping
    public ResponseEntity<SuccessResponse<PlacementResultResponse>> create(
            @RequestBody PlacementResult request) {

        PlacementResultResponse result =
                placementResultService.savePlacementResult(request);

        SuccessResponse<PlacementResultResponse> res =
                SuccessResponse.<PlacementResultResponse>builder()
                        .status(HttpStatus.CREATED.value())
                        .message("Placement Result saved successfully")
                        .data(result)
                        .build();

        return new ResponseEntity<>(res, HttpStatus.CREATED);
    }

   @PostMapping("/company/offer/send")
public ResponseEntity<SuccessResponse<String>> generate(
        @RequestBody OfferLetterRequest request) throws Exception {

    placementResultService.sendOfferLetter(request);

    SuccessResponse<String> res = SuccessResponse.<String>builder()
            .status(HttpStatus.OK.value())
            .message("Email sent successfully")
            .data("Offer letter sent successfully")
            .build();

    return ResponseEntity.ok(res);
}

    @PutMapping("/{id}")
    public ResponseEntity<SuccessResponse<PlacementResultResponse>> update(
            @PathVariable Long id,
            @RequestBody PlacementResult request) {

        PlacementResultResponse result =
                placementResultService.updatePlacementResult(id, request);

        SuccessResponse<PlacementResultResponse> res =
                SuccessResponse.<PlacementResultResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Placement Result updated successfully")
                        .data(result)
                        .build();

        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<SuccessResponse<String>> delete(@PathVariable Long id) {

        placementResultService.deletePlacementResult(id);

        SuccessResponse<String> res =
                SuccessResponse.<String>builder()
                        .status(HttpStatus.OK.value())
                        .message("Placement Result deleted successfully")
                        .data("Deleted Successfully")
                        .build();

        return ResponseEntity.ok(res);
    }
}