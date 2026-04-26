package app.Domain_Backend.routes;

import app.Domain_Backend.controllers.TrainingSessionController;
import app.Domain_Backend.security.Roles;
import app.Domain_Backend.services.TrainingSessionService;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;

public class TrainingSessionRoutes {

    private final TrainingSessionController controller;

    public TrainingSessionRoutes(TrainingSessionService service) {
        this.controller = new TrainingSessionController(service);
    }

    public EndpointGroup getRoutes() {
        return () -> {
            path("sessions", () -> {

                // my sessions (from JWT)
                get("my", controller.getMySessions(), Roles.USER, Roles.ADMIN);

                // sessions in plan
                get("plan/{planId}", controller.getByPlan(), Roles.USER, Roles.ADMIN);

                // create session in plan
                post("plan/{planId}", controller.create(), Roles.USER, Roles.ADMIN);

                get("{id}", controller.getById(), Roles.USER, Roles.ADMIN);

                put("{id}", controller.update(), Roles.USER, Roles.ADMIN);
                delete("{id}", controller.delete(), Roles.USER, Roles.ADMIN);
            });
        };
    }
}