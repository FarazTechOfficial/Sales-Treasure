package com.ecommerce.controller;
import com.ecommerce.dtos.UserDto;
import com.ecommerce.payloads.ApiResponseMessage;
import com.ecommerce.payloads.ImageResponse;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.services.FileService;
import com.ecommerce.services.UserService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping(value = "/users")
public class UserController {

    private final FileService fileService;
    private final UserService userService;
    @Value("${user.profile.image.path}")
    private String userImagePath;
    public UserController(FileService fileService, UserService userService) {
        this.fileService = fileService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ApiResponseMessage> create(@Valid @RequestBody UserDto userDto) {
        UserDto result = userService.save(userDto);
        ApiResponseMessage responseMessage = ApiResponseMessage.builder()
                .message("Successfully created!!")
                .status(HttpStatus.CREATED)
                .success(true)
                .data(result)
                .build();

        return new ResponseEntity<>(responseMessage, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseMessage> findById(@PathVariable String id){
        UserDto byID = userService.findByID(id);
        ApiResponseMessage responseMessage = ApiResponseMessage.builder()
                .message("Successfully created!!")
                .status(HttpStatus.OK)
                .success(true)
                .data(byID)
                .build();
        return new ResponseEntity<>(responseMessage, HttpStatus.OK);
    }
    @GetMapping("/allUser")
     public ResponseEntity<PageableResponse<UserDto>> getAll(
             @RequestParam(value = "sortedBy", defaultValue = "name", required = false) String sortedBy,
             @RequestParam(value = "sortedDir", defaultValue = "asc", required = false) String sortedDir,
             @RequestParam(value = "pageSize", defaultValue = "10", required = false) int pageSize,
             @RequestParam(value = "pageNo", defaultValue = "0", required = false) int pageNo
     ){
         PageableResponse<UserDto> userData = userService.getAll(pageNo, pageSize, sortedBy, sortedDir);
         return  new ResponseEntity<>(userData,HttpStatus.OK);

     }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseMessage> update(@PathVariable String id, @RequestBody UserDto userDto){
        UserDto update = userService.update(id, userDto);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Updated Successfully!!")
                .status(HttpStatus.OK)
                .success(true)
                .data(update)
                .build();
        return  new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseMessage> delete(@PathVariable String id){userService.delete(id);
        userService.delete(id);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Deleted Successfully!!")
                .status(HttpStatus.OK)
                .success(true)
                .data(null)
                .build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }
    @PostMapping("/image/{userId}")
    public ResponseEntity<ImageResponse> uploadImage(
            @RequestParam("userImage") MultipartFile multipartFile,
            @PathVariable String userId) throws IOException {
        String uploadfile = fileService.uploadFile(multipartFile, userImagePath);
        UserDto byID = userService.findByID(userId);
        byID.setImageName(uploadfile);
        userService.update(userId,byID);
        ImageResponse imageResponse = new ImageResponse().builder()
                .imageName(uploadfile)
                .message("File Saved Successfully")
                .status(HttpStatus.ACCEPTED)
                .success(true)
                .build();

        return new ResponseEntity<>(imageResponse,HttpStatus.ACCEPTED);
    }

    @GetMapping("image/{userId}")
    public void serveImage(
            @PathVariable String userId,
            HttpServletResponse response) throws IOException {
        UserDto id = userService.findByID(userId);
        InputStream inputStream = fileService.serveImage(userImagePath, id.getImageName());
        response.setContentType(MediaType.IMAGE_JPEG_VALUE);
        StreamUtils.copy(inputStream,response.getOutputStream());
    }
    @GetMapping("email/{getByEmail}")
    public ResponseEntity getUserById(@PathVariable String getByEmail){
        UserDto byEmail = userService.findByEmail(getByEmail);
        return new ResponseEntity(byEmail,HttpStatus.OK);
    }
    @GetMapping("bySubName/{subName}")
    public ResponseEntity<List<UserDto>> findAllBySubName(@PathVariable() String subName){
        List<UserDto> bySubName = userService.findBySubName(subName);
        return new ResponseEntity<>(bySubName, HttpStatus.OK);
    }

    @DeleteMapping("/deleteImage/{userId}")
    public ResponseEntity<ApiResponseMessage> deleteWithImage(@PathVariable String userId) throws IOException {
        userService.delete(userId, userImagePath);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("User Deleted Successfully !")
                .data(null)
                .status(HttpStatus.OK)
                .success(true)
                .build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }

}
