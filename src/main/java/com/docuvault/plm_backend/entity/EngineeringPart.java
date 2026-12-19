package com.docuvault.plm_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="engineering_parts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EngineeringPart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String partNumber;  // ENG-101

    @Column(nullable=false)
    private String name;

    private String description;

    @Column(nullable=false)
    private Integer currentVersion = 1;  // starts at version v1

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PartStatus status = PartStatus.AVAILABLE;  // null when AVAILABLE, olds user id when LOCKED

    private Long lockedByUserId;
}
