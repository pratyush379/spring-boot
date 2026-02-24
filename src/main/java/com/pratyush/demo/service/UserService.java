package com.pratyush.demo.service;


import com.pratyush.demo.model.User;
import com.pratyush.demo.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;




@Service
public class UserService {
    public UserService() {
    }

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Autowired
    private UserRepository userRepository;

    public  User createUser(User user){
       return userRepository.save(user);
    }

    public UserRepository getUserRepository() {
        return userRepository;
    }

    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers(){
        return  userRepository.findAll();
    }

    public  User getUserById(long id){
        return userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("user not found"));
    }

    public  User updateUserData(Long id,User user){
    User user1 = getUserById(id);
    user1.setName(user.getName());
    user1.setEmail(user.getEmail());
    return userRepository.save(user1);
    }

    public  void  deleteUser(long id){
        userRepository.deleteById(id);
    }


}
