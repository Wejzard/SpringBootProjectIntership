package com.SpringProject.SpringBootProject.controller;

import com.SpringProject.SpringBootProject.entity.Cities;
import com.SpringProject.SpringBootProject.entity.User;
import com.SpringProject.SpringBootProject.exception.ResourceNotFoundException;
import com.SpringProject.SpringBootProject.repository.CitiesRepository;
import com.SpringProject.SpringBootProject.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CitiesRepository citiesRepository;
    //return all users GET
    @GetMapping
    public Page<User> findAllUsers(Pageable pageable){
        return this.userRepository.findAll(pageable);
    }
    //get user by id GET
   @GetMapping("/{id}")
    public User findUserById(@PathVariable( value = "id") long userId){
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with this id: " + userId));
    }
    //create user POST
    @PostMapping
    public User createUser(@Valid @RequestBody User user) {
        return this.userRepository.save(user);
    }
    //update user -PUT
    @PutMapping("/{id}")
    public User updateUser(@Valid @RequestBody User user, @PathVariable("id") long userId){
        User existingUser = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with this id: " + userId));
        existingUser.setReport(user.getReport());
        existingUser.setName(user.getName());
        existingUser.setOrder(user.getOrder());
        existingUser.setSurname(user.getSurname());
        existingUser.setCity(user.getCity());
        existingUser.setContact(user.getContact());
        existingUser.setPayment(user.getPayment());
        return this.userRepository.save(existingUser);

    }
    //delete user -DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<User> deleteUser(@PathVariable("id") long userId){
        User existingUser = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with this id: " + userId));
        this.userRepository.delete(existingUser);
        return  ResponseEntity.ok().build();
    }


}
