package com.tryg.lokau2_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tryg.lokau2_api.dot.UpdateLukketRequest;
import com.tryg.lokau2_api.service.Lokau2WorkListService;

@RestController
@RequestMapping("/api/lokau2-worklist")
public class Lokau2WorkListController {

    @Autowired
    private Lokau2WorkListService lokau2WorkListService;

    // Endpoint to fetch records based on TYPE and SEGMENT
    @PostMapping("/get-list")
    public List<Object> getProcessedWorklistItems(@RequestBody FilterRequest request) {
        return lokau2WorkListService.getProcessedWorklistItemsByTypeSegmentSelskapsKodeAndLukket(
                request.getType(),
                request.getSegment(),
                request.getSelskapsKode(),
                request.getLukket());
    }

    @PutMapping("/update-lukket")
    public ResponseEntity<String> updateLukket(@RequestBody UpdateLukketRequest request) {
        boolean updated = lokau2WorkListService.updateLukket(
                request.getType(),
                request.getSelskapsKode(),
                request.getPolicyHolderId(),
                request.getRegnr());

        if (updated) {
            return ResponseEntity.ok("Lukket field updated successfully!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/aut-test")
    public String getMethodName() {
        return "This one too ";
    }

}
