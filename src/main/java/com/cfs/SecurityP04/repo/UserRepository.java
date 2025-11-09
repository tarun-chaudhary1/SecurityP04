package com.cfs.SecurityP04.repo;


import com.cfs.SecurityP04.Entity.AppUser;
import com.cfs.SecurityP04.Entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser,String>    {

    Optional<AppUser> findByUsername(String name);

}
