package com.ecommerce.transfer;
import com.ecommerce.dtos.OrderItemDto;
import com.ecommerce.dtos.UserDto;
import com.ecommerce.dtos.UserDto;
import com.ecommerce.entities.OrderItem;
import com.ecommerce.entities.User;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserTransformer implements Transformer<User, UserDto>{
    @Override
    public List<OrderItem> toEntityList(List<OrderItemDto> dto) {
        return null;
    }

    @Override
    public UserDto toDto(User entity) {
        UserDto UserDto = new UserDto();
        UserDto.setUserId(entity.getUserId());
        UserDto.setAbout(entity.getAbout());
        UserDto.setEmail(entity.getEmail());
        UserDto.setGender(entity.getGender());
        UserDto.setName(entity.getName());
        UserDto.setImageName(entity.getImageName());
        UserDto.setPassword(entity.getPassword());
        return  UserDto;
    }

    @Override
    public User toEntity(UserDto dto) {
        User user = new User();
        user.setUserId(dto.getUserId());
        user.setAbout(dto.getAbout());
        user.setEmail(dto.getEmail());
        user.setGender(dto.getGender());
        user.setName(dto.getName());
        user.setImageName(dto.getImageName());
        user.setPassword(dto.getPassword());
        return user;
    }

    public List<UserDto> toDtoList(List<User> user) {
        return user.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public User toUpdate(User entity, UserDto dto) {
        if(dto.getName()!=null){
            entity.setName(dto.getName());
        }
        if(dto.getPassword()!=null){
            entity.setPassword(dto.getPassword());
        }
        if(dto.getEmail()!=null){
            entity.setEmail(dto.getEmail());
        }
        if(dto.getAbout()!= null){
            entity.setAbout(dto.getAbout());
        }
        if(dto.getGender()!=null){
            entity.setGender(dto.getGender());
        }
        if(dto.getImageName()!=null){
            entity.setImageName(dto.getImageName());
        }
        return entity;
    }
}
