package com.example.chessclubsystem.Controllers;


import com.example.chessclubsystem.Api.ApiResponse;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Services.EmailService;
import com.example.chessclubsystem.Services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class UserController {

    private final UserService userService;
    private final EmailService emailService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.status(200).body(users);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user) {
        userService.addUser(user);
        if(user.getRole().equals("PLAYER")){
            emailService.sendEmail(user.getEmail(),
                    "Welcome to Chess Club!",
                    "Your account has been created successfully");
        }else if(user.getRole().equals("COACH")){
            emailService.sendEmail(user.getEmail(),
                    "Welcome to Chess Club!",
                    "Please provide the required documents to activate your account\n" +
                            "1.your passport\n2.your picture\n3.your FIDE id" +
                            "\nactivating your account will take from 1-5 days   ");
        }
        return ResponseEntity.status(200).body(new ApiResponse("successfully added"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id,@Valid @RequestBody User user) {
        userService.updateUser(id, user);
        return ResponseEntity.status(200).body(new ApiResponse("user updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("user deleted successfully"));
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        return ResponseEntity.status(200).body(user);
    }

    @GetMapping("/email")
    public ResponseEntity<?> getByEmail(@RequestParam String email) {
        User user = userService.getUserByEmail(email);
        if (user == null) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        return ResponseEntity.status(200).body(user);
    }

    @PutMapping("/accept/{adminId}/{coachEmail}")
    public ResponseEntity<?> acceptCoach(@PathVariable Integer adminId,@PathVariable String coachEmail){
        userService.acceptCoach(adminId, coachEmail);
        emailService.sendEmail(
                coachEmail,
                "Coach Role Approved",
                "Your request to become a coach has been accepted by the admin."
        );
        return ResponseEntity.status(200).body(new ApiResponse("message"));
    }

}