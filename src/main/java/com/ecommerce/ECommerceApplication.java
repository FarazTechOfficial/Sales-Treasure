package com.ecommerce;

import com.ecommerce.entities.Role;
import com.ecommerce.entities.User;
import com.ecommerce.repositories.RoleRepository;
import com.ecommerce.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import java.util.List;
import java.util.UUID;

@SpringBootApplication
@EnableWebMvc
public class ECommerceApplication implements CommandLineRunner {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public ECommerceApplication(UserRepository userRepository, PasswordEncoder passwordEncoder, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    public static void main(String[] args) {

        SpringApplication.run(ECommerceApplication.class, args);

    }

    @Override
    public void run(String... args) throws Exception {

        Role role1 = roleRepository.findByRoleName("ROLE_ADMIN").orElse(null);
        Role role2 = roleRepository.findByRoleName("ROLE_GUEST").orElse(null);

        if (role1 == null) {
            role1 = new Role();
            role1.setRoleId(UUID.randomUUID().toString());
            role1.setRoleName("ROLE_GUEST");
            roleRepository.save(role1);
        }

        if (role2 == null) {
            role2 = new Role();
            role2.setRoleId(UUID.randomUUID().toString());
            role2.setRoleName("ROLE_ADMIN");
            roleRepository.save(role2);
        }

        User user = userRepository.findByEmail("faisal@gmail.com").orElse(null);
        if (user == null) {
            user = new User();
            user.setUserId(UUID.randomUUID().toString());
            user.setName("faisal");
            user.setPassword(passwordEncoder.encode("faisal123"));
            user.setEmail("faisal@gmail.com");
            user.setRoles(List.of(role2));
            userRepository.save(user);
            System.out.println("User is created: ");
        }
    }

}
