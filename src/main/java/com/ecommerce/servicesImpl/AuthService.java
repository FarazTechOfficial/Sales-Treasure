package com.ecommerce.servicesImpl;

import com.ecommerce.dtos.LoginDto;
import com.ecommerce.entities.User;
import com.ecommerce.helper.AuthUtil;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
private final AuthenticationManager authenticationManager;
private final AuthUtil authUtil;
    public LoginDto login(LoginDto loginDto){
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginDto.getEmail(),loginDto.getPassword()));
        User user = (User) auth.getPrincipal();
        String token = authUtil.generateJwtToken(user);
        return  LoginDto.builder()
                .token(token)
                .email(user.getEmail())
                .build();
    }

}
