package com.example.savephoto.service;

import com.example.savephoto.model.MyFile;

public interface FileService {

    void saveFile(MyFile file);

    MyFile findById(int id);
}
