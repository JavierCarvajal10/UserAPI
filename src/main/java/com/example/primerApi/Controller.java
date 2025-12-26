package com.example.primerApi;

import com.example.primerApi.models.DTO.User.UserDTO;
import com.example.primerApi.service.UserService;
import org.springframework.data.annotation.Id;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/")
public class Controller {

    private UserService userService;

    public Controller(UserService userService) {
        this.userService = userService;
    }

    //Get METHOD
    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        return ResponseEntity.ok(userService.getUsers());
    }

    // Post METHOD
    @PostMapping("/users")
    public ResponseEntity<UserDTO> postUsers(@RequestBody UserDTO userData){
        return ResponseEntity.ok(userService.createUser(userData));
    }

    // Put Method to update user
    @PutMapping("/users")
    public ResponseEntity<UserDTO> putUsers( @PathVariable Long id, @RequestBody UserDTO dataToUpdate){
        return ResponseEntity.ok(userService.updateUsers(id, dataToUpdate));
    }








}
