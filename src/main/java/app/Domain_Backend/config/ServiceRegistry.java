package app.Domain_Backend.config;

import app.AI_Backend.services.AIService;
import app.Domain_Backend.daos.TrainingPlanDAO;
import app.Domain_Backend.daos.TrainingSegmentDAO;
import app.Domain_Backend.daos.TrainingSessionDAO;
import app.Domain_Backend.daos.UserDAO;
import app.Domain_Backend.services.TrainingPlanService;
import app.Domain_Backend.services.TrainingSegmentService;
import app.Domain_Backend.services.TrainingSessionService;
import jakarta.persistence.EntityManagerFactory;

public class ServiceRegistry {

    public final TrainingSessionService trainingSessionService;
    public final TrainingSegmentService trainingSegmentService;
    public final TrainingPlanService trainingPlanService;
    public final AIService aiService;

    public ServiceRegistry(EntityManagerFactory emf) {

        // -------------------------
        // DAOs (DATA ACCESS LAYER)
        // -------------------------
        TrainingPlanDAO planDAO = new TrainingPlanDAO(emf);
        TrainingSegmentDAO segmentDAO = new TrainingSegmentDAO(emf);
        TrainingSessionDAO sessionDAO = new TrainingSessionDAO(emf);
        UserDAO userDAO = new UserDAO(emf);

        // -------------------------
        // SERVICES (BUSINESS LAYER)
        // -------------------------
        this.trainingPlanService = new TrainingPlanService(planDAO,userDAO);
        this.trainingSegmentService = new TrainingSegmentService(segmentDAO);
        this.trainingSessionService = new TrainingSessionService(sessionDAO,userDAO);

        this.aiService = new AIService(trainingSessionService);
    }
}