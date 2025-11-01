package com.example.demo.entitymongo;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection="files")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileEntitymongo {

	@Id
	private String id;

	@Column(name = "fileName")
	private String fileName;
	
	@Column(name = "fileTye")
	private String fileType;

	@Column(columnDefinition = "longblob")
	@Lob
	private byte[] data;
	
	@CreationTimestamp
	@Column(name = "created_date", updatable = false)
	private LocalDateTime createdDate;
	
	@UpdateTimestamp
	@Column(name = "updatedDate", updatable = false)
	private LocalDateTime updatedDate;
	
}
