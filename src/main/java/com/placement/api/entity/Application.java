package com.placement.api.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Job job;

    @ManyToOne
    private User applicant;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private Date appliedDate;

    private String resume;

    // ✅ Constructor
    public Application() {}

    // ✅ Getters
    public Long getId() {
        return id;
    }

    public Job getJob() {
        return job;
    }

    public User getApplicant() {
        return applicant;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public Date getAppliedDate() {
        return appliedDate;
    }

    public String getResume() {
        return resume;
    }

    // ✅ Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public void setApplicant(User applicant) {
        this.applicant = applicant;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public void setAppliedDate(Date appliedDate) {
        this.appliedDate = appliedDate;
    }

    public void setResume(String resume) {
        this.resume = resume;
    }
}