package com.ecommerce.transfer;

import com.ecommerce.dtos.OrderItemDto;
import com.ecommerce.dtos.RoleDto;
import com.ecommerce.dtos.RoleDto;
import com.ecommerce.dtos.UserDto;
import com.ecommerce.entities.OrderItem;
import com.ecommerce.entities.Role;
import com.ecommerce.entities.User;
import org.springframework.stereotype.Component;

import java.util.List;

//@Component
public class RoleTransformer implements Transformer<Role, RoleDto>{

    public Role toEntity(RoleDto RoleDto){
        Role role = new Role();
        role.setRoleId(role.getRoleId());
        role.setRoleName(RoleDto.getRoleName());
        return role;
    }

    @Override
    public Role toUpdate(Role entity, RoleDto dto) {
        return null;
    }

    @Override
    public List<RoleDto> toDtoList(List<Role> entity) {
        return null;
    }

    @Override
    public List<OrderItem> toEntityList(List<OrderItemDto> dto) {
        return null;
    }

    public RoleDto toDto(Role role){
        RoleDto RoleDto = new RoleDto();
        RoleDto.setRoleId(role.getRoleId());
        RoleDto.setRoleName(role.getRoleName());
        return RoleDto;
    }

}
