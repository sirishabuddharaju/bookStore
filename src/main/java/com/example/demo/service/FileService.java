package com.example.demo.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.FileResponse;

public interface FileService {

	 public FileResponse uploadFile(MultipartFile file) throws IOException;

	 public List<FileResponse> uploadMultipleFiles(MultipartFile[] files) throws IOException;
	
}
