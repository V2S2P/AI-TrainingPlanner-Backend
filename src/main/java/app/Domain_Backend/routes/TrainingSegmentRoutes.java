package app.Domain_Backend.routes;

import app.Domain_Backend.controllers.TrainingSegmentController;
import app.Domain_Backend.security.Roles;
import app.Domain_Backend.services.TrainingSegmentService;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;

public class TrainingSegmentRoutes {

    private final TrainingSegmentController controller;

    public TrainingSegmentRoutes(TrainingSegmentService service) {
        this.controller = new TrainingSegmentController(service);
    }

    public EndpointGroup getRoutes() {
        return () -> {
            path("segments", () -> {

                // USER + ADMIN
                get(controller.getAll(), Roles.USER, Roles.ADMIN);
                get("{id}", controller.getById(), Roles.USER, Roles.ADMIN);

                // Create segment under session
                post("session/{sessionId}", controller.create(), Roles.USER, Roles.ADMIN);

                // Update / delete
                put("{id}", controller.update(), Roles.USER, Roles.ADMIN);
                delete("{id}", controller.delete(), Roles.USER, Roles.ADMIN);
            });
        };
    }
}