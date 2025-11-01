package com.example.demo.serviceimpl;


import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.FileEntity;
import com.example.demo.entitymongo.FileEntitymongo;
import com.example.demo.model.FileResponse;
import com.example.demo.repoitory.FileRepository;
import com.example.demo.repoitorymongo.MongoFileRepository;
import com.example.demo.service.FileService;

@Service
public class FileServiceImpl implements  FileService{

	@Autowired
	private FileRepository fileRepository;
	@Autowired
	private MongoFileRepository mongoFileRepository;

	@Override
	public FileResponse uploadFile(MultipartFile file) throws IOException {
		FileEntity entity = new FileEntity();
        entity.setFileName(file.getOriginalFilename());
        entity.setFileType(file.getContentType());
        entity.setData(file.getBytes());
//using mysql
        FileEntity saved = fileRepository.save(entity);
        
        //using mongodb
        FileEntitymongo  entity1 = new FileEntitymongo();
        entity1.setFileName(file.getOriginalFilename());
        entity1.setFileType(file.getContentType());
        entity1.setData(file.getBytes());
        mongoFileRepository.save(entity1);
        

        return mapToResponse(saved);
	}


    @Override
    public List<FileResponse> uploadMultipleFiles(MultipartFile[] files) throws IOException {
        return Arrays.stream(files)
                .map(file -> {
                    try {
                        return uploadFile(file);
                    } catch (IOException e) {
                        // Log and skip failed files
                        return null;
                    }
                })
                .filter(f -> f != null)
                .collect(Collectors.toList());
    }

    private FileResponse mapToResponse(FileEntity entity) {
        FileResponse response = new FileResponse();
        response.setId(entity.getId());
        response.setFileName(entity.getFileName());
        response.setFileType(entity.getFileType());
        response.setCreatedDate(entity.getCreatedDate());
        response.setUpdatedDate(entity.getUpdatedDate());
        return response;
    }
}


	
	

