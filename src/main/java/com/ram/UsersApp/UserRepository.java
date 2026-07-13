package com.ram.UsersApp;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Repository
public interface UserRepository extends CrudRepository<User,Long>, PagingAndSortingRepository<User, Long> {
    Optional<User> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
}

// when you run the Users app, Spring Data reSt inspects your application
// and gets your repositories. Based on the domain classes, it will create several
// endpoints that accept any http requests and more, the access will be using the
// domain model in this case User class, and it will generate the /users (lowercase
// and plural, thanks to the evo inflector library) endpoint. the response will be
// always based on HAL+JSON media type/content-type, so you need to know how
// to handle those responses.