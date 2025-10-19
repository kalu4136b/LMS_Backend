package com.lms.lms.Repos;

import com.lms.lms.Enums.Role;
import com.lms.lms.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<Users, Long> {


    Optional<Users> findById(Long id);

    List<Users>findbyRole(Role role);

    Role Role(String role);
}
