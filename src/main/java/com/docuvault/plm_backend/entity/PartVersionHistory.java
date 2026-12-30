package com.docuvault.plm_backend.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name="part_version_history")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class PartVersionHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Long partId;

    @Column(nullable=false)
    private Integer versionNumber;

    @Column(nullable=false)
    private String changeSummary;

    @Column(nullable=false)
    private Long modifiedBy;

    @Column(length = 1000)
    private String diffDetails; // old to new changes

    private String reviewStatus; // pending_review/ approved/ rejected

    @Column(nullable=false)
    private LocalDateTime createdAt;

}
