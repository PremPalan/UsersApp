package com.ram.UsersApp;

import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User,String>{}