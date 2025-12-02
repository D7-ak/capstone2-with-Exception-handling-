package com.example.chessclubsystem.Services;

import com.example.chessclubsystem.Api.ApiException;
import com.example.chessclubsystem.Models.TrainingSession;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.TrainingSessionRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainingSessionService {

    private final TrainingSessionRepo sessionRepo;
    private final UserRepo userRepo;

    public List<TrainingSession> getAllSessions() {
        return sessionRepo.findAll();
    }

    public void addSession(TrainingSession session) {
        User coach = userRepo.findUsersById(session.getCoachId());
        if (coach == null) {
            throw new ApiException("Coach not found");
        }
        if (!coach.getRole().equalsIgnoreCase("COACH")) {
            throw new ApiException("User is not a COACH");
        }
        if(!coach.getIsCoachActive()){
            throw new ApiException("coach account not accepted yet");
        }
        sessionRepo.save(session);
    }

    public void updateSession(Integer id, TrainingSession newSession) {

        TrainingSession old = sessionRepo.findTrainingSessionById(id);
        if (old == null) {
            throw new ApiException( "Training session not found");
        }

        User coach = userRepo.findUsersById(newSession.getCoachId());
        if (coach == null) {
            throw new ApiException( "Coach not found");
        }

        if (!coach.getRole().equalsIgnoreCase("COACH")) {
            throw new ApiException( "User is not a COACH");
        }
        if(!coach.getIsCoachActive()){
            throw new ApiException( "coach account not accepted yet");
        }

        old.setCoachId(newSession.getCoachId());
        old.setTopic(newSession.getTopic());
        old.setDescription(newSession.getDescription());
        old.setLevel(newSession.getLevel());
        old.setDate(newSession.getDate());
        old.setCapacity(newSession.getCapacity());

        sessionRepo.save(old);
    }

    public void deleteSession(Integer id) {

        TrainingSession session = sessionRepo.findTrainingSessionById(id);
        if (session == null) {
            throw new ApiException("Training session not found") ;
        }

        sessionRepo.delete(session);
    }

    public TrainingSession getSessionById(Integer id) {
        return sessionRepo.findTrainingSessionById(id);
    }

    public List<TrainingSession> getSessionsByCoach(Integer coachId) {
        return sessionRepo.findTrainingSessionByCoachId(coachId);
    }
}
