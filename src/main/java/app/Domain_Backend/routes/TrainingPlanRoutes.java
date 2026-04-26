package app.Domain_Backend.routes;

import app.Domain_Backend.controllers.TrainingPlanController;
import app.Domain_Backend.security.Roles;
import app.Domain_Backend.services.TrainingPlanService;
import io.javalin.apibuilder.EndpointGroup;

import static io.javalin.apibuilder.ApiBuilder.*;

public class TrainingPlanRoutes {

    private final TrainingPlanController controller;

    public TrainingPlanRoutes(TrainingPlanService service) {
        this.controller = new TrainingPlanController(service);
    }

    public EndpointGroup getRoutes() {
        return () -> {
            path("plans", () -> {

                post("my", controller.createMyPlan(), Roles.USER, Roles.ADMIN);

                get("my", controller.getMyPlans(), Roles.USER, Roles.ADMIN);

                get("{id}", controller.getById(), Roles.USER, Roles.ADMIN);

                put("{id}", controller.update(), Roles.USER, Roles.ADMIN);

                delete("{id}", controller.delete(), Roles.USER, Roles.ADMIN);
            });
        };
    }
}