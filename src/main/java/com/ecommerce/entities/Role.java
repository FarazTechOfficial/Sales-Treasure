package com.ecommerce.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Role {
    @Id
    private String  roleId;
    private String roleName;
    @ManyToMany(fetch = FetchType.LAZY,mappedBy = "roles")
    private List<User> userList = new ArrayList<>();
}
