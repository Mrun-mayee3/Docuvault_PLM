package com.docuvault.plm_backend.repository;

import com.docuvault.plm_backend.entity.EngineeringPart;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PartRepository extends JpaRepository<EngineeringPart,Long> {
    Optional<EngineeringPart> findByPartNumber(String partNumber);
}
