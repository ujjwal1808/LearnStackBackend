package com.lms.service;

import java.time.LocalDateTime;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.multipart.MultipartFile;

import com.lms.dto.InstructorDTO;
import com.lms.dto.LoginDTO;
import com.lms.dto.LoginResponseDTO;
import com.lms.dto.RegisterDTO;
import com.lms.dto.UserUpdateDTO;
import com.lms.dto.UpdateProfileDTO;
import com.lms.entities.Role;
import com.lms.entities.User;
import com.lms.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	private String Default_Image = "https://res.cloudinary.com/deu72p04q/image/upload/v1784487141/user-profile-icon-flat-style-member-avatar-vector-illustration-isolated-background-human-permission-sign-business-concept_157943-15752_r4ebjm.avif";

    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    // Register User
    public String register(RegisterDTO dto) {

        if(userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists.");
        }

        User user = new User();

        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());

        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setProfileImage(Default_Image);

        user.setRole(dto.getRole());

        user.setActive(false);
        user.setPhone(dto.getPhone());
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        return "User Registered Successfully.";

    }
    
    public String updateProfileImage(MultipartFile updateProfile, Long id) {
    	User user = userRepository.findById(id).orElseThrow();
    	String profileURL = cloudinaryService.uploadFile(updateProfile);
    	user.setProfileImage(profileURL);
    	userRepository.save(user);
    	return "Profile Image Updated";
    }
    
    public String updateUserDetails(UserUpdateDTO userToUpdate) {
    	User user = userRepository.findById(userToUpdate.getId()).orElseThrow();
    	
    	user.setFullName(userToUpdate.getFullName());
    	user.setPhone(userToUpdate.getPhone());
    	userRepository.save(user);
    	return "user updated successfully";
    	
    }
    
    


    // Login
    public LoginResponseDTO login(LoginDTO dto) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(),
                        dto.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid Email"));

        String token = jwtService.generateToken(userDetails);

        return new LoginResponseDTO(
                token,
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                user.getProfileImage(),
                user.getPhone(),
                user.getCreatedAt(),
                user.getSkills(),
                user.getBio(),
                user.getExperience()
        );

    }
    
    public LoginResponseDTO GetUserById(Long id) {
    	User user = userRepository.findById(id).orElseThrow();
    	return new LoginResponseDTO(
                null,
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole(),
                user.getProfileImage(),
                user.getPhone(),
                user.getCreatedAt(),
                user.getSkills(),
                user.getBio(),
                user.getExperience()
        );
    }
    
    public LoginResponseDTO EditInstructor(InstructorDTO instructor) {
    	User user  = userRepository.findById(instructor.getId()).orElseThrow();
    	
    	user.setBio(instructor.getBio());
    	user.setPhone(instructor.getPhone());
    	user.setExperience(instructor.getExperience());
    	user.setSkills(instructor.getSkills());
    	
    	userRepository.save(user);
    	
    	
    	
    	return modelMapper.map(user, LoginResponseDTO.class);
    	
    }
    
   

}