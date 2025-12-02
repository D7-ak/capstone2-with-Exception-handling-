
package com.example.chessclubsystem.Services;

import com.example.chessclubsystem.Api.ApiException;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepo userRepo;

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public void addUser(User user) {
        if (user.getRole().equalsIgnoreCase("ADMIN")) {
            throw new ApiException("You cannot create ADMIN through registration");
        }

        user.setIsCoachActive(false);
        userRepo.save(user);
    }

    public void updateUser(Integer id, User updatedUser) {
        User old = userRepo.findUsersById(id);
        if (old == null) {
            throw new ApiException("User not found") ;
        }
        if (updatedUser.getRole().equalsIgnoreCase("ADMIN")) {
            throw new ApiException( "Cannot change role to ADMIN");
        }
        if (!old.getEmail().equals(updatedUser.getEmail())) {
            if (userRepo.existsByEmail(updatedUser.getEmail())) {
                throw new ApiException( "Email already exists");
            }
        }
        old.setName(updatedUser.getName());
        old.setEmail(updatedUser.getEmail());
        old.setPassword(updatedUser.getPassword());
        old.setRole(updatedUser.getRole());
        userRepo.save(old);
    }
    public void deleteUser(Integer id) {
        User user = userRepo.findUsersById(id);
        if (user == null) {
            throw new ApiException("User not found") ;
        }
        userRepo.delete(user);
    }

        public void acceptCoach(Integer adminId,String coachEmail){
            User coach = userRepo.findUserByEmail(coachEmail);

            if(!(userRepo.findUsersById(adminId).getRole().equals("ADMIN"))){
                throw new ApiException("only admin can accept coach request ");
            }
            if(userRepo.findUserByEmail(coachEmail)==null){
                throw new ApiException("coach email not found");
            }
            if(!(userRepo.findUserByEmail(coachEmail).getRole().equals("COACH"))){
                throw new ApiException("email owner is not applying for coaching role");
            }
            coach.setIsCoachActive(true);

            userRepo.save(coach);
        }

    public User getUserById(Integer id) {
        return userRepo.findUsersById(id);
    }

    public User getUserByEmail(String email) {
        return userRepo.findUserByEmail(email);
    }
}