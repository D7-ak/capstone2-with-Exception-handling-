package com.example.chessclubsystem.Services;

import com.example.chessclubsystem.Api.ApiException;
import com.example.chessclubsystem.Models.TrainingRegistration;
import com.example.chessclubsystem.Models.TrainingSession;
import com.example.chessclubsystem.Models.User;
import com.example.chessclubsystem.Repo.TrainingRegistrationRepo;
import com.example.chessclubsystem.Repo.TrainingSessionRepo;
import com.example.chessclubsystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TrainingRegistrationService {

    private final TrainingRegistrationRepo regRepo;
    private final TrainingSessionRepo sessionRepo;
    private final UserRepo userRepo;

    public List<TrainingRegistration> getAllRegistrations() {
        return regRepo.findAll();
    }

    public void addRegistration(TrainingRegistration reg) {
        User user = userRepo.findUsersById(reg.getUserId());
        if (user == null) {
            throw new ApiException("User not found") ;
        }
        TrainingSession session = sessionRepo.findTrainingSessionById(reg.getSessionId());
        if (session == null) {
            throw new ApiException("Training session not found");
        }

        // Check if user already registered
        List<TrainingRegistration> registrations =
                regRepo.findTrainingRegistrationBySessionId(reg.getSessionId());

        for (TrainingRegistration r : registrations) {
            if (r.getUserId().equals(reg.getUserId())) {
                throw new ApiException("User already registered in this training session");
            }
        }

        // Check capacity
        if (registrations.size() >= session.getCapacity()) {
            throw new ApiException("Training session is full");
        }

        reg.setRegisteredAt(LocalDate.now());
        regRepo.save(reg);
    }

    public void deleteRegistration(Integer id) {

        TrainingRegistration reg = regRepo.findTrainingRegistrationById(id);

        if (reg == null) {
            throw new ApiException("Registration not found") ;
        }

        regRepo.delete(reg);
    }

    public TrainingRegistration getRegistrationById(Integer id) {
        return regRepo.findTrainingRegistrationById(id);
    }

    public List<TrainingRegistration> getRegistrationsBySession(Integer sessionId) {
        return regRepo.findTrainingRegistrationBySessionId(sessionId);
    }

    public List<TrainingRegistration> getRegistrationsByUser(Integer userId) {
        return regRepo.findTrainingRegistrationByUserId(userId);
    }
}
