package app.Domain_Backend.config;


import app.AI_Backend.routes.AIRoutes;
import app.Domain_Backend.routes.TrainingPlanRoutes;
import app.Domain_Backend.routes.TrainingSegmentRoutes;
import app.Domain_Backend.routes.TrainingSessionRoutes;
import app.Domain_Backend.security.SecurityRoutes;
import io.javalin.apibuilder.EndpointGroup;

public class RoutesRegistry {

    private final TrainingSessionRoutes trainingSessionRoutes;
    private final TrainingPlanRoutes trainingPlanRoutes;
    private final TrainingSegmentRoutes trainingSegmentRoutes;
    private final SecurityRoutes securityRoutes;
    private final AIRoutes aiRoutes;

    public RoutesRegistry(ServiceRegistry services) {
        this.trainingPlanRoutes = new TrainingPlanRoutes(services.trainingPlanService);
        this.trainingSegmentRoutes = new TrainingSegmentRoutes(services.trainingSegmentService);
        this.trainingSessionRoutes = new TrainingSessionRoutes(services.trainingSessionService);
        this.securityRoutes = new SecurityRoutes();

        this.aiRoutes = new AIRoutes(services.aiService);
    }

    public EndpointGroup getRoutes() {
        return () -> {
            trainingSessionRoutes.getRoutes().addEndpoints();
            trainingPlanRoutes.getRoutes().addEndpoints();
            trainingSegmentRoutes.getRoutes().addEndpoints();
            securityRoutes.getSecurityRoutes().addEndpoints();
            SecurityRoutes.getSecuredRoutes().addEndpoints();


            aiRoutes.getRoutes().addEndpoints();
        };
    }
}
