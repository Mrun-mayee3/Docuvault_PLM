package com.docuvault.plm_backend.dto;

import lombok.Data;

@Data
public class CheckInRequestDTO {
    private String name;
    private String description;
    private String changeSummary;  // reason : why this version was change
}
