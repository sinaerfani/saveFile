package com.example.savephoto.service;

import com.example.savephoto.model.MyFile;
import com.example.savephoto.repository.FileRepository;
import org.springframework.stereotype.Service;

@Service
public class FileServiceImpl implements FileService {

    private final FileRepository fileRepository;

    public FileServiceImpl(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    @Override
    public void saveFile(MyFile file) {
        fileRepository.save(file);
    }

    @Override
    public MyFile findById(int id) {
       return fileRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("file.not.found"));
    }
}
