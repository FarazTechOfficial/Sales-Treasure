package com.ecommerce.controller;
import com.ecommerce.dtos.LoginDto;
import com.ecommerce.dtos.UserDto;
import com.ecommerce.payloads.ApiResponseMessage;
import com.ecommerce.services.UserService;
import com.ecommerce.servicesImpl.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {
    private final UserService userService;
    private final AuthService authService;
    @PostMapping("/register-user")
    public ResponseEntity<ApiResponseMessage> registerUser(@RequestBody UserDto userDto){
        UserDto save = userService.save(userDto);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Registered Successfully!!")
                .status(HttpStatus.OK)
                .success(true)
                .data(save)
                .build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }
    @PostMapping("/login")
    public ResponseEntity<ApiResponseMessage> loginUser(@RequestBody LoginDto loginDto){
        LoginDto login = authService.login(loginDto);
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .message("Logged In Successfully!!")
                .status(HttpStatus.OK)
                .success(true)
                .data(login)
                .build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.OK);
    }

}
