package com.docuvault.plm_backend.service;

import com.docuvault.plm_backend.dto.PartRequestDTO;
import com.docuvault.plm_backend.entity.EngineeringPart;
import com.docuvault.plm_backend.entity.PartStatus;
import com.docuvault.plm_backend.repository.PartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service //Tells Spring: "Create an object (Bean) of this class and manage it in your IoC container"
@RequiredArgsConstructor // Lombok generates a constructor for all 'final' fields (Constructor Injection!)
public class PartService {
    private final PartRepository partRepository;

    public EngineeringPart createPart(PartRequestDTO request) {
        EngineeringPart part = new EngineeringPart();
        part.setPartNumber(request.getPartNumber());
        part.setName(request.getName());
        part.setDescription(request.getDescription());
        part.setCurrentVersion(1);
        part.setStatus(PartStatus.AVAILABLE);

        return partRepository.save(part); //Saves to MySQL and returns the saved row
    }

    public List<EngineeringPart> getAllParts() {
        return partRepository.findAll(); //Runs SELECT * FROM engineering_parts
    }
}
