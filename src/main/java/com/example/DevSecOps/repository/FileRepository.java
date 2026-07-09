package com.example.DevSecOps.repository;


import com.example.DevSecOps.entity.FileEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FileRepository extends JpaRepository<FileEntity, Long> {

    List<FileEntity> findByUploadedBy(String username);

    Optional<FileEntity> findByIdAndUploadedBy(Long id, String username);
}