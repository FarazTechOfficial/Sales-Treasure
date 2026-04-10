package com.ecommerce.services;

import org.springframework.web.multipart.MultipartFile;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public interface FileService {

    String uploadFile(MultipartFile multipartFile, String path) throws IOException;

    InputStream serveImage(String path,String name) throws FileNotFoundException;
}