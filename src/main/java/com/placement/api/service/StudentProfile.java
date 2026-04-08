package com.placement.api.service;

import com.placement.api.entity.User;

import lombok.*;

// Removed @Entity annotation to avoid duplicate entity name conflict
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfile {

    private Long id;

    private User user;

    private String phone;
    private String university;
    private String department;
    private Integer passoutYear;
    private Double cgpa;

    private String skills;              // ✅ MUST EXIST
    private String bio;                 // ✅ MUST EXIST
    private String profilePictureUrl;   // ✅ MUST EXIST
    private String resumeUrl;           // ✅ MUST EXIST
}