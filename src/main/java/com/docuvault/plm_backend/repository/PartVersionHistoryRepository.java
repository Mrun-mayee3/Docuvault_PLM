package com.docuvault.plm_backend.repository;

import com.docuvault.plm_backend.entity.PartVersionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PartVersionHistoryRepository extends JpaRepository<PartVersionHistory,Long> {
    List<PartVersionHistory> findByPartIdOrderByVersionNumberDesc(Long partId);
}
