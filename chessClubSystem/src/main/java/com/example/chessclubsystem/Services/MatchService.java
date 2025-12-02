package com.example.chessclubsystem.Services;

import com.example.chessclubsystem.Api.ApiException;
import com.example.chessclubsystem.Models.Match;
import com.example.chessclubsystem.Models.PlayerRating;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.MatchRepo;
import com.example.chessclubsystem.Repo.PlayerRatingRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepo matchRepo;
    private final UserRepo userRepo;
    private final PlayerRatingRepo playerRatingRepo;
    private final ChatGPTService chatGPTService;
    private final EmailService emailService;

    public List<Match> getAllMatches() {
        return matchRepo.findAll();
    }

    public void addMatch(Match match) {
        User white = userRepo.findUsersById(match.getWhitePlayerId());
        if (white == null) {
            throw new ApiException("White player not found") ;
        }
        User black = userRepo.findUsersById(match.getBlackPlayerId());
        if (black == null) {
            throw new ApiException("Black player not found");
        }
        if (match.getWhitePlayerId().equals(match.getBlackPlayerId())) {
            throw new ApiException("Player cannot play against himself");
        }
        PlayerRating whiteRating = playerRatingRepo.findPlayerRatingByUserId(match.getWhitePlayerId());
        if (whiteRating == null) {
            throw new ApiException("White player has no rating record");
        }
        PlayerRating blackRating = playerRatingRepo.findPlayerRatingByUserId(match.getBlackPlayerId());
        if (blackRating == null) {
            throw new ApiException("Black player has no rating record");
        }
        switch (match.getResult()) {
            case "WHITE":
                whiteRating.setRating(whiteRating.getRating()+10);
                blackRating.setRating(blackRating.getRating()-10);
                break;
            case "BLACK":
                blackRating.setRating(blackRating.getRating()+ 10);
                whiteRating.setRating(whiteRating.getRating()-10);
                break;
            case "DRAW":
                whiteRating.setRating(whiteRating.getRating()+1);
                blackRating.setRating(blackRating.getRating()+1);
                break;
            default:
                throw new ApiException("Invalid match result");
        }
        playerRatingRepo.save(whiteRating);
        playerRatingRepo.save(blackRating);
        matchRepo.save(match);
    }


    public void updateMatch(Integer id, Match newMatch) {
        Match old = matchRepo.findMatchById(id);
        if (old == null) {
            throw new ApiException("Match not found") ;
        }
        User white = userRepo.findUsersById(newMatch.getWhitePlayerId());
        if (white == null) {
            throw new ApiException("White player not found");
        }
        User black = userRepo.findUsersById(newMatch.getBlackPlayerId());
        if (black == null) {
            throw new ApiException("Black player not found");
        }
        old.setWhitePlayerId(newMatch.getWhitePlayerId());
        old.setBlackPlayerId(newMatch.getBlackPlayerId());
        old.setResult(newMatch.getResult());
        old.setMoves(newMatch.getMoves());
        matchRepo.save(old);
    }

    public void deleteMatch(Integer id) {
        Match match = matchRepo.findMatchById(id);
        if (match == null) {
            throw new ApiException("Match not found");
        }
        matchRepo.delete(match);
    }

    public Match getMatchById(Integer id) {
        Match match = matchRepo.findMatchById(id);
        if(match==null){
            throw new ApiException("Match not found");
        }
        return match;
    }


    public List<Match> getMatchesForUser(Integer userId) {
        List<Match> white = matchRepo.findMatchByWhitePlayerId(userId);
        List<Match> black = matchRepo.findMatchByBlackPlayerId(userId);
        white.addAll(black);
        if(white.isEmpty()){
            throw new ApiException("No matches found for this user");
        }
            return white;
    }
    public void analyzeUserAndEmail(Integer userId) {
        User user = userRepo.findUsersById(userId);
        if (user == null) throw new ApiException("User not found") ;
        List<String> moves = matchRepo.findAllMovesByUser(userId);
        if (moves.isEmpty()) throw new ApiException("No matches found for this user") ;
        String combined = String.join("\n\n", moves);
        String prompt = """
        Analyze these game moves...
        %s
        """.formatted(combined);
        String analysis = chatGPTService.askChatGPT(prompt);
        emailService.sendEmail(user.getEmail(),
                "Your Chess Analysis Report",
                analysis);

    }

}