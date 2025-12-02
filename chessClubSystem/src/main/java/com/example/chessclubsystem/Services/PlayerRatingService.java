package com.example.chessclubsystem.Services;


import com.example.chessclubsystem.Api.ApiException;
import com.example.chessclubsystem.Models.PlayerRating;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.PlayerRatingRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerRatingService {

    private final PlayerRatingRepo playerRatingRepo;
    private final UserRepo userRepo;

    public List<PlayerRating> getAllRatings() {
        return playerRatingRepo.findAll();
    }

    public void addRating(Integer userId) {

        User user = userRepo.findUsersById(userId);
        if (user == null) {
            throw new ApiException( "User not found");
        }

        // Player cannot have multiple rating rows
        PlayerRating existing = playerRatingRepo.findPlayerRatingByUserId(userId);
        if (existing != null) {
            throw new ApiException("Player already has a rating record");
        }

        PlayerRating rating = new PlayerRating(null, userId, 1000);
        playerRatingRepo.save(rating);
        throw new ApiException("Player rating initialized successfully");
    }
    public void updateRating(Integer id, PlayerRating newRating) {

        PlayerRating old = playerRatingRepo.findPlayerRatingById(id);

        if (old == null) {
            throw new ApiException("Rating record not found");
        }
        old.setRating(newRating.getRating());
        playerRatingRepo.save(old);
    }

    public void deleteRating(Integer id) {

        PlayerRating rating = playerRatingRepo.findPlayerRatingById(id);
        if (rating == null) {
        throw new ApiException("Rating record not found") ;
        }
        playerRatingRepo.delete(rating);

    }

    public PlayerRating getByUserId(Integer userId) {
        return playerRatingRepo.findPlayerRatingByUserId(userId);
    }

    public List<PlayerRating> getTopPlayers() {
        return playerRatingRepo.findAllByOrderByRatingDesc();
    }
}