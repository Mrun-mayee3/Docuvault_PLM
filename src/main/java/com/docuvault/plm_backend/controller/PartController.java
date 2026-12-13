package com.docuvault.plm_backend.controller;

import com.docuvault.plm_backend.dto.PartRequestDTO;
import com.docuvault.plm_backend.entity.EngineeringPart;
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
    private final PartService partService; // Dependency Injection

    // POST http://localhost:8080/api/parts
    @PostMapping
    public ResponseEntity<EngineeringPart> createPart(@Valid @RequestBody PartRequestDTO request){
        EngineeringPart created = new EngineeringPart();
        return new ResponseEntity<>(created, HttpStatus.CREATED); //returns 201 Created
    }

    // GET http://localhost:8080/api/parts
    @GetMapping
    public ResponseEntity<List<EngineeringPart>> getAllParts() {
        return ResponseEntity.ok(partService.getAllParts()); // Returns 200 OK
    }

}
