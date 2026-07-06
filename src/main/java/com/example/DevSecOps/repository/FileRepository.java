package com.example.DevSecOps.repository;

import com.example.DevSecOps.entity.FileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRepository extends JpaRepository<FileEntity, Long> {
}
