package com.ram.UsersApp;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Repository
public interface UserRepository extends CrudRepository<User,Long> {
    Optional<User> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}

//  note that we are adding the @Transactional annotation, which allows us to have a
// thread-safe call