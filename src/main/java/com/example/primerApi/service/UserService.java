package com.example.primerApi.service;

import com.example.primerApi.models.DTO.User.UserDTO;
import com.example.primerApi.models.Entity.UserEntity;
import com.example.primerApi.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository repositoryUser;

    public UserService(UserRepository repositoryUser) {
        this.repositoryUser = repositoryUser;
    }

    // Method to convert from Entity to DTO 
    public UserDTO converToDto(UserEntity entity){
        UserDTO userDto = new UserDTO();

        userDto.setId(entity.getId());
        userDto.setFirstName(entity.getFirstName());
        userDto.setLastName(entity.getLastName());
        userDto.setAge(entity.getAge());
        userDto.setCellphoneNumber(entity.getCellphoneNumber());

        return userDto;
    }

    // Method to get all the users
    public List<UserDTO> getUsers(){
        List<UserEntity> users = repositoryUser.findAll();

        List<UserDTO> usersDTO = new ArrayList<>();

        for (UserEntity user : users) {
            usersDTO.add(converToDto(user));

        }

        return usersDTO;

    }

    // Method to get a user by id
    public UserDTO getUserById(Long id){

        // Search the user by ID
        UserEntity entity = repositoryUser.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));


        // Return the entity in DTO format
        return converToDto(entity);

    }
    
    //Method to create a user
    @Transactional
    public UserDTO createUser(UserDTO infoUser){

        // Is created a user
        UserEntity entity = new UserEntity();

        entity.setFirstName(infoUser.getFirstName());
        entity.setLastName(infoUser.getLastName());
        entity.setAge(infoUser.getAge());
        entity.setCellphoneNumber(infoUser.getCellphoneNumber());

        // Save the user
        UserEntity savedUser = repositoryUser.save(entity);


        // Return the user that was already created
        return converToDto(savedUser);
    }


    // Method to update a user
    @Transactional
    public UserDTO updateUsers(Long id, UserDTO dto){

        // Search the user by the ID
        UserEntity entity = repositoryUser.findById(id)
                .orElseThrow( () -> new RuntimeException("User not found") );

        // Insert the fields to update
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setAge(dto.getAge());
        entity.setCellphoneNumber(dto.getCellphoneNumber());

        // Database operation
        UserEntity saved = repositoryUser.save(entity);


        // Return the upload user
        return converToDto(saved);

    }


    // Method to delete a user
    @Transactional
    public UserDTO deleteUser(Long id){

        // Search the user
        UserEntity user = repositoryUser.findById(id)
                .orElseThrow( () -> new RuntimeException("Usuario no encontrado"));

        // Delete the user
        repositoryUser.delete(user);

        // Return the user that was deleted
        return converToDto(user);

    }
    
    
    
    


}
