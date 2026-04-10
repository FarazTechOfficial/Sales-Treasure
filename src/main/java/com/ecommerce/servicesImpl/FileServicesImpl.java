package com.ecommerce.servicesImpl;
import com.ecommerce.exception.BadApiException;
import com.ecommerce.services.FileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;
@Service
class FileServicesImpl implements FileService {

    private Logger logger = LoggerFactory.getLogger(FileServicesImpl.class);

    @Override
    public String uploadFile(MultipartFile multipartFile, String path) throws IOException {

       String getOriginalName = multipartFile.getOriginalFilename();
       String extension = getOriginalName.substring(getOriginalName.lastIndexOf("."));
       String uuidName = UUID.randomUUID().toString();
       String uuidNameWithExtension = uuidName+extension;
       String finalname = path+uuidNameWithExtension;


       if(!extension.equalsIgnoreCase(".png") || !extension.equalsIgnoreCase(".jpg") || !extension.equalsIgnoreCase("jpeg")){
           File folder = new File(path);
           if(!folder.exists()){
               folder.mkdirs();
           }
           Files.copy(multipartFile.getInputStream(), Paths.get(finalname));
           return  uuidNameWithExtension;

       }else {
           throw new BadApiException("This :" + extension +" is not acceptable");
       }
    }

    @Override
    public InputStream serveImage(String path, String name) throws FileNotFoundException {

        String fullPath = path + File.separator + name;
        InputStream inputStream = new FileInputStream(fullPath);

        return inputStream;
    }


}