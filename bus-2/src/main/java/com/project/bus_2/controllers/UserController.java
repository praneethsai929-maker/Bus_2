package com.project.bus_2.controllers;

import com.project.bus_2.entities.User;
import com.project.bus_2.models.ResponseModel;
import com.project.bus_2.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired private UserService userService;

    @PostMapping("/assign")
    public ResponseModel<User> assignRole(@RequestParam String userName, @RequestParam String role) {
        return new ResponseModel<>(HttpStatus.OK.value(), "Role assigned", userService.assignRole(userName, role));
    }

    @GetMapping("/all")
    public ResponseModel<List<User>> listAll() {
        return new ResponseModel<>(HttpStatus.OK.value(), "Users fetched", userService.listAll());
    }
}