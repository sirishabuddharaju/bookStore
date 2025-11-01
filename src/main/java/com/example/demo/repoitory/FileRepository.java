package com.example.demo.repoitory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.FileEntity;

public interface FileRepository extends JpaRepository<FileEntity,Long>{

}
