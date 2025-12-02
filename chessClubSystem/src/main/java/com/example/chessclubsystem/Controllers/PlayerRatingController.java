package com.example.chessclubsystem.Controllers;


import com.example.chessclubsystem.Api.ApiResponse;
import com.example.chessclubsystem.Models.PlayerRating;
import com.example.chessclubsystem.Services.PlayerRatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/rating")
public class PlayerRatingController {

    private final PlayerRatingService ratingService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllRatings() {
        List<PlayerRating> ratings = ratingService.getAllRatings();
        return ResponseEntity.status(200).body(ratings);
    }

    @PostMapping("/init/{userId}")
    public ResponseEntity<?> initRating(@PathVariable Integer userId) {
        ratingService.addRating(userId);
        return ResponseEntity.status(200).body(new ApiResponse("rating initialized successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateRating(@PathVariable Integer id,
                                          @Valid @RequestBody PlayerRating rating) {
        ratingService.updateRating(id, rating);
        return ResponseEntity.status(200).body(new ApiResponse("Player rating updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteRating(@PathVariable Integer id) {

        ratingService.deleteRating(id);

        return ResponseEntity.status(200).body(new ApiResponse("Player rating deleted successfully"));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getByUserId(@PathVariable Integer userId) {
        PlayerRating rating = ratingService.getByUserId(userId);
        if (rating == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Rating not found"));
        }
        return ResponseEntity.status(200).body(rating);
    }

    @GetMapping("/leaderboard")
    public ResponseEntity<?> leaderboard() {
        return ResponseEntity.status(200).body(ratingService.getTopPlayers());
    }

}

