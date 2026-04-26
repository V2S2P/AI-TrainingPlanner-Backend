package app.Domain_Backend.controllers;

import app.Domain_Backend.dtos.TrainingPlanRequestDTO;
import app.Domain_Backend.entities.TrainingPlan;
import app.Domain_Backend.services.TrainingPlanService;
import dk.bugelhartmann.UserDTO;
import io.javalin.http.Handler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TrainingPlanController implements IController {

    private final TrainingPlanService service;

    // Logger til generel logging
    private static final Logger logger = LoggerFactory.getLogger(TrainingPlanController.class);

    // Logger til debug-specifik information (kan bruges til tracing)
    private static final Logger debugLogger = LoggerFactory.getLogger("app");

    public TrainingPlanController(TrainingPlanService service) {
        this.service = service;
    }

    @Override
    public Handler create() {
        return ctx -> ctx.status(501).result("Not implemented");
    }
    @Override
    public Handler getById() {
        return ctx -> ctx.status(501).result("Not implemented");
    }
    @Override
    public Handler getAll() {
        return ctx -> ctx.status(501).result("Not implemented");
    }
    @Override
    public Handler update() {
        return ctx -> ctx.status(501).result("Not implemented");
    }
    @Override
    public Handler delete() {
        return ctx -> ctx.status(501).result("Not implemented");
    }

    public Handler createMyPlan() {
        return ctx -> {
            UserDTO user = ctx.attribute("user");

            TrainingPlanRequestDTO dto =
                    ctx.bodyAsClass(TrainingPlanRequestDTO.class);

            ctx.json(service.createPlan(dto, user.getUsername()));
        };
    }
    public Handler getMyPlans() {
        return ctx -> {
            UserDTO user = ctx.attribute("user");

            ctx.json(service.getUserPlans(user.getUsername()));
        };
    }
}