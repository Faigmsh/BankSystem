package com.delivery.banksystem.controller;

import com.delivery.banksystem.model.UserModel;
import com.delivery.banksystem.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/version1/banksystem")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    //get sorgusu
    @GetMapping()
    public ResponseEntity<List<UserModel>>getAllLibraries(){
        List<UserModel>userModel=userService.getAllUser();
        return ResponseEntity.ok(userModel);
    }
    // post sorgusu
    @PostMapping()
    public ResponseEntity<UserModel>createUser(@RequestBody UserModel userModel){
        UserModel savedUser = userService.createUserModel(userModel);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }
}
