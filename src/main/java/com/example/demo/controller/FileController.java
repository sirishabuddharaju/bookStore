package com.example.demo.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.FileResponse;
import com.example.demo.service.FileService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Files Uploading ",description = "Uploading files to DB")
@RestController
public class FileController {
 
	@Autowired
	private FileService fileService;
	
	@Operation(summary = "Upload Files ",description = "e commerece online Files uploading ")
    @ApiResponses({
     @ApiResponse(responseCode = "201",description = "File Uploaded Sucessfully"),
     @ApiResponse(responseCode = "400",description = "File Uploading failed"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	@PostMapping("/upload")
    public ResponseEntity<FileResponse> uploadFile(@RequestParam("file") MultipartFile file) throws IOException {
        FileResponse response = fileService.uploadFile(file);
        return ResponseEntity.ok(response);
    }

	@Operation(summary = "Upload multiple Files ",description = "e commerece online multiple  Files uploading once ")
    @ApiResponses({
     @ApiResponse(responseCode = "201",description = "Files Uploaded Sucessfully"),
     @ApiResponse(responseCode = "400",description = "Files Uploading failed"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
    @PostMapping("/upload-multiple")
    public ResponseEntity<List<FileResponse>> uploadMultipleFiles(@RequestParam("files") MultipartFile[] files) throws IOException {
        List<FileResponse> responses = fileService.uploadMultipleFiles(files);
        return ResponseEntity.ok(responses);
    }
}
	
	
	
	
	
	
	
	
	
	
