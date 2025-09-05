package com.skillsync.backend.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobDTO {

    private String title;
    private String description;
    private String location;
    private String requiredSkills;
}
