package com.skillsync.backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplicationDTO {

    private Long userId;
    private Long jobId;
    private String status;
}