package app.AI_Backend.routes;

import app.AI_Backend.controllers.AIController;
import app.AI_Backend.services.AIService;
import app.Domain_Backend.security.Roles;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.path;
import static io.javalin.apibuilder.ApiBuilder.post;

public class AIRoutes {
    private final AIController aiController;

    public AIRoutes(AIService aiService) {
        this.aiController = new AIController(aiService);
    }
    public EndpointGroup getRoutes() {
        return () -> {
            path("ai", () -> {
                // Chat endpoint
                post("chat", aiController.chat(), Roles.ADMIN, Roles.USER);

                post("confirm", aiController.confirm(), Roles.USER, Roles.ADMIN);

                post("execute", aiController.execute(), Roles.USER, Roles.ADMIN);

            });
        };
    }
}
