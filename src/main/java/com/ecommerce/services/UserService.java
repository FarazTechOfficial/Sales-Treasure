package com.ecommerce.services;

import com.ecommerce.dtos.UserDto;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.payloads.PaginationResponse;
import org.springframework.security.core.userdetails.UserDetails;

import java.awt.print.Pageable;
import java.io.IOException;
import java.util.List;

public interface UserService{
    UserDto save(UserDto userDto);
    UserDto findByID(String id);
    void delete(String id);
    UserDto update(String id,UserDto userDto);
    PageableResponse<UserDto> getAll(int pageNumber, int pageSize, String sortedBy, String sortedDir);
    UserDto findByEmail(String email);
    List<UserDto> findBySubName(String subName);
    void delete(String id, String path) throws IOException;
}
