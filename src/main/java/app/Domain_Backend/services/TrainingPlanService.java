package app.Domain_Backend.services;

import app.Domain_Backend.daos.TrainingPlanDAO;
import app.Domain_Backend.daos.UserDAO;
import app.Domain_Backend.dtos.TrainingPlanRequestDTO;
import app.Domain_Backend.dtos.TrainingPlanResponseDTO;
import app.Domain_Backend.entities.TrainingPlan;
import app.Domain_Backend.entities.User;
import app.Domain_Backend.mappers.TrainingPlanMapper;

import java.util.List;
import java.util.stream.Collectors;

public class TrainingPlanService {

    private final TrainingPlanDAO trainingPlanDAO;
    private final UserDAO userDAO;

    public TrainingPlanService(TrainingPlanDAO trainingPlanDAO, UserDAO userDAO) {
        this.trainingPlanDAO = trainingPlanDAO;
        this.userDAO = userDAO;
    }

    // CREATE PLAN
    public TrainingPlanResponseDTO createPlan(TrainingPlanRequestDTO dto, String username) {

        User user = userDAO.findByUsername(username);

        if (user == null) {
            throw new RuntimeException("User not found: " + username);
        }

        TrainingPlan plan = TrainingPlanMapper.toEntity(dto);
        plan.setUser(user);

        TrainingPlan saved = trainingPlanDAO.create(plan);

        return TrainingPlanMapper.toResponseDTO(saved);
    }

    // GET USER PLANS
    public List<TrainingPlanResponseDTO> getUserPlans(String username) {

        return trainingPlanDAO.getByUser(username)
                .stream()
                .map(TrainingPlanMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    // GET SINGLE PLAN
    public TrainingPlanResponseDTO getPlan(int id) {

        TrainingPlan plan = trainingPlanDAO.getById(id);

        if (plan == null) {
            throw new RuntimeException("Plan not found: " + id);
        }

        return TrainingPlanMapper.toResponseDTO(plan);
    }
}