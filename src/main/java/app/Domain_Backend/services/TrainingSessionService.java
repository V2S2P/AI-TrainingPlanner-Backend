package app.Domain_Backend.services;

import app.Domain_Backend.daos.TrainingSessionDAO;
import app.Domain_Backend.daos.UserDAO;
import app.Domain_Backend.dtos.TrainingSessionRequestDTO;
import app.Domain_Backend.dtos.TrainingSessionResponseDTO;
import app.Domain_Backend.entities.TrainingSession;
import app.Domain_Backend.entities.User;
import app.Domain_Backend.mappers.TrainingSessionMapper;

import java.util.List;
import java.util.stream.Collectors;

public class TrainingSessionService {

    private final TrainingSessionDAO sessionDAO;
    private final UserDAO userDAO;

    public TrainingSessionService(TrainingSessionDAO sessionDAO, UserDAO userDAO) {
        this.sessionDAO = sessionDAO;
        this.userDAO = userDAO;
    }

    public TrainingSessionResponseDTO createSession(
            TrainingSessionRequestDTO dto,
            int planId,
            String username
    ) {
        User user = userDAO.findByUsername(username);

        if (user == null) {
            throw new RuntimeException("User not found: " + username);
        }

        TrainingSession session = TrainingSessionMapper.toEntity(dto);
        session.setUser(user);

        TrainingSession saved = sessionDAO.create(session, planId);

        return TrainingSessionMapper.toResponseDTO(saved);
    }

    // CREATE SESSION
    public TrainingSession createSessionForAIWithPlan(
            TrainingSession session,
            String username,
            int planId
    ) {
        User user = userDAO.findByUsername(username);

        if (user == null) {
            throw new RuntimeException("User not found: " + username);
        }

        session.setUser(user);

        return sessionDAO.create(session, planId);
    }

    public TrainingSession createSessionForAI(TrainingSession session, String username) {
        User user = userDAO.findByUsername(username);

        if (user == null) {
            throw new RuntimeException("User not found: " + username);
        }

        session.setUser(user);

        return sessionDAO.create(session);
    }

    // GET USER SESSIONS
    // API METHODS (for controllers)
    public List<TrainingSessionResponseDTO> getUserSessions(String username) {
        return sessionDAO.getByUser(username)
                .stream()
                .map(TrainingSessionMapper::toResponseDTO)
                .toList();
    }

    // INTERNAL METHODS (for AI / backend logic)
    public List<TrainingSession> getUserSessionsEntity(String username) {
        return sessionDAO.getByUser(username);
    }

    // GET PLAN SESSIONS
    public List<TrainingSessionResponseDTO> getPlanSessions(int planId) {
        return sessionDAO.getByPlan(planId)
                .stream()
                .map(TrainingSessionMapper::toResponseDTO)
                .toList();
    }

    public List<TrainingSession> getPlanSessionsEntity(int planId) {
        return sessionDAO.getByPlan(planId);
    }

    // GET SINGLE SESSION
    public TrainingSessionResponseDTO getSession(int id) {

        TrainingSession session = sessionDAO.getById(id);

        if (session == null) {
            throw new RuntimeException("Session not found: " + id);
        }

        return TrainingSessionMapper.toResponseDTO(session);
    }

    // DELETE
    public void deleteSession(int id) {
        sessionDAO.deleteById(id);
    }

    // UPDATE
    public TrainingSessionResponseDTO updateSession(
            int id,
            TrainingSessionRequestDTO dto
    ) {

        TrainingSession existing = sessionDAO.getById(id);

        if (existing == null) {
            throw new RuntimeException("Session not found: " + id);
        }

        existing.setDateTime(dto.getDateTime());
        existing.setDurationInMinutes(dto.getDurationInMinutes());
        existing.setExerciseType(dto.getExerciseType());
        existing.setZone(dto.getZone());
        existing.setTitle(dto.getTitle());
        existing.setNotes(dto.getNotes());

        TrainingSession updated = sessionDAO.update(id, existing);

        return TrainingSessionMapper.toResponseDTO(updated);
    }
    public TrainingSession updateSessionEntity(TrainingSession session) {
        return sessionDAO.update(session.getId(), session);
    }
    /*
    public TrainingSession updateSessionEntity(TrainingSession session) {
    return sessionDAO.update(session.getId(), session);
    }
     */
}