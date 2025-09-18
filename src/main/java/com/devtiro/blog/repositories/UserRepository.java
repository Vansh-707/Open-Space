package com.devtiro.blog.repositories;

import com.devtiro.blog.domain.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

// user repo to magae user data acess opertaions . 
 
@Repository
public interface UserRepository extends JpaRepository<User, UUID> { // extends to connect the  user domain entity form domain/entities folder . 

    Optional<User> findByEmail(String email); // this is by default method that JPA spring provides, so, we do not need to implement it . 

}
