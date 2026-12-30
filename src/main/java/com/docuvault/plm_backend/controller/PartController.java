package com.docuvault.plm_backend.controller;

import com.docuvault.plm_backend.dto.CheckInRequestDTO;
import com.docuvault.plm_backend.dto.PartRequestDTO;
import com.docuvault.plm_backend.entity.EngineeringPart;
import com.docuvault.plm_backend.entity.PartVersionHistory;
import com.docuvault.plm_backend.service.PartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //Tells Spring: "This class handles Web HTTP requests and returns JSON"
@RequestMapping("/api/parts") //Base URL for all endpoints in this class
@RequiredArgsConstructor
public class PartController {
    private final PartService partService; // Dependency Injection.
    // private final PartService partService; + @RequiredArgsConstructor: Tells Spring, "When you create PartController, automatically plug that PartService object into it." (This is Constructor Dependency Injection = you never write new PartService() yourself.)

    // POST http://localhost:8080/api/parts
    @PostMapping // create new part
    public ResponseEntity<EngineeringPart> createPart(@Valid @RequestBody PartRequestDTO request){
        EngineeringPart created = partService.createPart(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED); //returns 201 Created
    }

    // GET http://localhost:8080/api/parts
    @GetMapping // show all parts present in Database
    public ResponseEntity<List<EngineeringPart>> getAllParts() {
        return ResponseEntity.ok(partService.getAllParts()); // Returns 200 OK
    }

    // Endpoint for check out
    // POST http://localhost:8080/api/parts/1/checkout?userId=101
    @PostMapping("/{partId}/checkout")
    public ResponseEntity<EngineeringPart> checkOutPart(
            @PathVariable Long partId,
            @RequestParam Long userId) {
        /* @PathVariable Long partId: URL ke beech mein jo 1 hai (/parts/1/checkout), usko utha kar partId variable mein daalta hai.
        @RequestParam Long userId: Question mark ? ke baad jo userId=101 likha hai, usko utha kar userId variable mein daalta hai.*/

        EngineeringPart lockedPart = partService.checkOutPart(partId, userId);
        return ResponseEntity.ok(lockedPart);
    }

    // endpoint for check in
    // POST http://localhost:8080/api/parts/1/checkin?userId=101
    @PostMapping("/{partId}/checkin")
    public ResponseEntity<EngineeringPart> checkInPart(
            @PathVariable Long partId,
            @RequestParam Long userId,
            @RequestBody CheckInRequestDTO request) {
        EngineeringPart unlockedPart = partService.checkInPart(partId, userId, request);
        return ResponseEntity.ok(unlockedPart);
    }
    @GetMapping("/{partId}/history")
    public ResponseEntity<List<PartVersionHistory>> getPartHistory(@PathVariable Long partId){
        return ResponseEntity.ok(partService.getPartHistory(partId));
    }
}
