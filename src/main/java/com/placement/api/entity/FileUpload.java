package com.placement.api.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

import com.placement.api.dto.FileUploadDTO;

@Entity
@Table(name = "file_uploads")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FileUpload {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String originalFileName;

    @Column(nullable = false)
    private String fileName;

    @Column(nullable = false)
    private String fileUrl;

    @Column(nullable = false)
    private String fileType; // resume, profile_picture, etc.

    @Column(nullable = false)
    private Long fileSize; // in bytes

    @Column(name = "uploaded_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private Date uploadedAt = new Date();

    @Column(name = "updated_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
    private Date updatedAt = new Date();

	public Long getId() {
		// TODO Auto-generated method stub
		return null;
	}

	public FileUploadDTO getUser() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getOriginalFileName() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getFileName1() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getFileUrl() {
		// TODO Auto-generated method stub
		return null;
	}

	public String getFileType() {
		// TODO Auto-generated method stub
		return null;
	}

	public Long getFileSize() {
		// TODO Auto-generated method stub
		return null;
	}

	public Object getUploadedAt() {
		// TODO Auto-generated method stub
		return null;
	}

	public void setUser(User user2) {
		// TODO Auto-generated method stub
		
	}

	public void setOriginalFileName(String originalFileName2) {
		// TODO Auto-generated method stub
		
	}

	public void setFileName(String fileName2) {
		// TODO Auto-generated method stub
		
	}

	public void setFileUrl(String string) {
		// TODO Auto-generated method stub
		
	}

	public void setFileType(String fileType2) {
		// TODO Auto-generated method stub
		
	}

	public void setFileSize(long size) {
		// TODO Auto-generated method stub
		
	}

	public String getFileName() {
		// TODO Auto-generated method stub
		return null;
	}
}
