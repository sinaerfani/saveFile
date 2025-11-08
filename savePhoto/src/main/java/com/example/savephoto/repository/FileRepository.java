package com.example.savephoto.repository;

import com.example.savephoto.model.MyFile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileRepository extends JpaRepository<MyFile, Integer> {
}
