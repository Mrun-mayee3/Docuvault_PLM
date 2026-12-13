package com.docuvault.plm_backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PartRequestDTO {
    @NotBlank(message="Part number is required")
    private String partNumber;

    @NotBlank(message = "Part name is required")
    private String name;

    private String description;
}
