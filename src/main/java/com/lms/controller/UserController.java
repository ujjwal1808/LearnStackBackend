package com.lms.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.lms.dto.InstructorDTO;
import com.lms.dto.LoginDTO;
import com.lms.dto.LoginResponseDTO;
import com.lms.dto.RegisterDTO;
import com.lms.dto.UpdateProfileDTO;
import com.lms.dto.UserUpdateDTO;
import com.lms.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "https://learnstack-cdac.netlify.app")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterDTO dto){

        return new ResponseEntity<>(
                userService.register(dto),
                HttpStatus.CREATED
        );

    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(
            @RequestBody LoginDTO dto){

        return ResponseEntity.ok(
                userService.login(dto)
        );

    }
    
    @PutMapping("/updateProfilePhoto/{id}")
    public String updateProfile(@RequestParam("image") MultipartFile image, @PathVariable Long id) {
    	return userService.updateProfileImage(image, id);
    }
    
    @PutMapping("/update")
    public String updateUser(@RequestBody UserUpdateDTO userToUpdate) {
    	return userService.updateUserDetails(userToUpdate);
    }
    
    @GetMapping("/getprofile/{id}")
    public ResponseEntity<LoginResponseDTO> userResponse(@PathVariable Long id){
    	return ResponseEntity.ok(
                userService.GetUserById(id)
        );
    }
    
    @PutMapping("/update/instructor")
    public ResponseEntity<?> updateInstructor(@RequestBody InstructorDTO instructorToUpdate) {
    	return ResponseEntity.ok(userService.EditInstructor(instructorToUpdate));
    }
    
   
   

}
