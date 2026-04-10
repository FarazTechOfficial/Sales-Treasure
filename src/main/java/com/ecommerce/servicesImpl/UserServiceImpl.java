package com.ecommerce.servicesImpl;
import com.ecommerce.dtos.UserDto;
import com.ecommerce.entities.User;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.helper.Helper;
import com.ecommerce.payloads.PageableResponse;
import com.ecommerce.repositories.UserRepository;
import com.ecommerce.services.UserService;
import com.ecommerce.transfer.UserTransformer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserTransformer userTransformer;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, UserTransformer userTransformer, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userTransformer = userTransformer;
        this.passwordEncoder = passwordEncoder;
    }
    @Override
    public UserDto save(UserDto userDto) {
        Optional<User> byEmail = userRepository.findByEmail(userDto.getEmail());
        if (byEmail.isPresent()) {
            throw new ResourceNotFoundException("Email already registered");
        }
        User user = userTransformer.toEntity(userDto);
        user.setUserId(UUID.randomUUID().toString());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        User savedUser = userRepository.save(user);
        return userTransformer.toDto(savedUser);
    }


    @Override
    public UserDto findByID(String id) {
            User user = userRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
            return userTransformer.toDto(user);
    }

    @Override
    public void delete(String id) {
        userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User id is not correct or does not exist"));
        userRepository.deleteById(id);
    }

    @Override
    public UserDto update(String id, UserDto userDto) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        userTransformer.toUpdate(user,userDto);
        User save = userRepository.save(user);
        return userTransformer.toDto(save);
    }

    @Override
    public PageableResponse<UserDto> getAll(int pageNumber, int pageSize, String sortedBy, String sortedDir) {
        Sort sort = (sortedDir.equalsIgnoreCase("des")) ? (Sort.by(sortedBy).descending()) : (Sort.by(sortedBy)).ascending();
        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize, sort);
        Page<User> page = userRepository.findAll(pageRequest);
        return Helper.getPageableResponse(page,new UserTransformer());
    }

    @Override
    public UserDto findByEmail(String email) {
        User byEmail = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        return userTransformer.toDto(byEmail);
    }

    @Override
    public List<UserDto> findBySubName(String subName) {
        List<User> byNameContaining = userRepository.findByNameContaining(subName);
        return userTransformer.toDtoList(byNameContaining);
    }

    @Override
    public void delete(String id, String path) throws IOException {
        User user = userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("User Already Does Not Exists!"));
        String finalPath = path + File.separator + user.getImageName();
        userRepository.deleteById(id);
        Files.delete(Path.of(finalPath));
    }




}
