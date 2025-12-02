package com.example.chessclubsystem.Services;


import com.example.chessclubsystem.Api.ApiException;
import com.example.chessclubsystem.Models.Tournament;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.TournamentRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TournamentService {

    private final TournamentRepo tournamentRepo;
    private final UserRepo userRepo;

    public List<Tournament> getAllTournaments() {
        return tournamentRepo.findAll();
    }

    public void addTournament(Tournament tournament) {

        User creator = userRepo.findUsersById(tournament.getCreatedBy());

        if (creator == null) {
            throw new ApiException("Creator (coach) not found") ;
        }

        if (!creator.getRole().equalsIgnoreCase("COACH")) {
            throw new ApiException("Only COACH can create a tournament");
        }
        if(!creator.getIsCoachActive()){
            throw new ApiException("coach account not activated yet");
        }

        tournamentRepo.save(tournament);
    }

    public void updateTournament(Integer id, Tournament newTournament) {

        Tournament old = tournamentRepo.findTournamentById(id);
        if (old == null) {
            throw new ApiException("Tournament not found") ;
        }

        User creator = userRepo.findUsersById(newTournament.getCreatedBy());
        if (creator == null) {
            throw new ApiException("Creator (coach) not found");
        }

        if (!creator.getRole().equalsIgnoreCase("COACH")) {
            throw new ApiException("Only COACH can create a tournament");
        }
        if(!creator.getIsCoachActive()){
            throw new ApiException("coach account not activated yet");
        }

        old.setName(newTournament.getName());
        old.setType(newTournament.getType());
        old.setDate(newTournament.getDate());
        old.setMaxPlayers(newTournament.getMaxPlayers());
        tournamentRepo.save(old);
    }

    public void deleteTournament(Integer id) {

        Tournament tournament = tournamentRepo.findTournamentById(id);

        if (tournament == null) {
            throw new ApiException( "Tournament not found");
        }
        tournamentRepo.delete(tournament);
    }

    public Tournament getTournamentById(Integer id) {
        return tournamentRepo.findTournamentById(id);
    }
}
