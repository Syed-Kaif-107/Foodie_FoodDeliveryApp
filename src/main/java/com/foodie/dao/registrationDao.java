package com.foodie.dao;
import com.foodie.model.registration;

public interface registrationDao {
     int addUser(registration user);
     registration GetUser(String email);
}
