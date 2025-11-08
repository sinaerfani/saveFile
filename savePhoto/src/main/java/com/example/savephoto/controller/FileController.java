package com.example.savephoto.controller;

import com.example.savephoto.model.MyFile;
import com.example.savephoto.service.FileService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/files")
public class FileController {

    private final FileService fileService;

    public FileController(FileService photoService) {
        this.fileService = photoService;
    }

    @PostMapping
    public ResponseEntity<String> save(MultipartFile file) {
        MyFile myFile = new MyFile();
        try{
            myFile.setFile(file.getBytes());
            myFile.setType(file.getContentType());
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
        fileService.saveFile(myFile);
        return ResponseEntity.ok("http://localhost:8080/files/"+myFile.getId());
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getFile(@PathVariable int id) {
        MyFile myFile = fileService.findById(id);
        return  ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(myFile.getType()))
                .body(myFile.getFile());
    }
}
