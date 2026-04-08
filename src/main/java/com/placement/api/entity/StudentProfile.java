package com.placement.api.entity;

import com.placement.api.dto.StudentProfileDTO;
import com.placement.api.entity.User;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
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
	public void setUser(User user2) {
		// TODO Auto-generated method stub
		
	}
	public void setPhone(String phone2) {
		// TODO Auto-generated method stub
		
	}
	public void setUniversity(String university2) {
		// TODO Auto-generated method stub
		
	}
	public void setDepartment(String department2) {
		// TODO Auto-generated method stub
		
	}
	public void setPassoutYear(Object passoutYear2) {
		// TODO Auto-generated method stub
		
	}
	public void setCgpa(Object cgpa2) {
		// TODO Auto-generated method stub
		
	}
	public void setSkills(String skills2) {
		// TODO Auto-generated method stub
		
	}
	public void setBio(String bio2) {
		// TODO Auto-generated method stub
		
	}
	public void setProfilePictureUrl(String profilePictureUrl2) {
		// TODO Auto-generated method stub
		
	}
	public void setResumeUrl(String resumeUrl2) {
		// TODO Auto-generated method stub
		
	}
	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}
	public StudentProfileDTO getUser() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getPhone() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getUniversity() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getDepartment() {
		// TODO Auto-generated method stub
		return null;
	}
	public Integer getPassoutYear() {
		// TODO Auto-generated method stub
		return null;
	}
	public Double getCgpa() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getSkills() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getBio() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getProfilePictureUrl() {
		// TODO Auto-generated method stub
		return null;
	}
	public String getResumeUrl() {
		// TODO Auto-generated method stub
		return null;
	}
}