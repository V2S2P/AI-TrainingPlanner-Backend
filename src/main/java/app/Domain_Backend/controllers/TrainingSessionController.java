package app.Domain_Backend.controllers;

import app.Domain_Backend.dtos.TrainingSessionRequestDTO;
import app.Domain_Backend.services.TrainingSessionService;
import dk.bugelhartmann.UserDTO;
import io.javalin.http.Handler;
import io.javalin.http.UnauthorizedResponse;

public class TrainingSessionController {

    private final TrainingSessionService service;

    public TrainingSessionController(TrainingSessionService service) {
        this.service = service;
    }

    // CREATE session in a plan
    public Handler create() {
        return ctx -> {

            UserDTO user = ctx.attribute("user");

            if (user == null) {
                throw new UnauthorizedResponse("No user");
            }

            int planId = Integer.parseInt(ctx.pathParam("planId"));
            TrainingSessionRequestDTO dto = ctx.bodyAsClass(TrainingSessionRequestDTO.class);

            ctx.json(service.createSession(dto, planId, user.getUsername()));
        };
    }

    // GET single session
    public Handler getById() {
        return ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            ctx.json(service.getSession(id));
        };
    }

    // GET sessions for a plan
    public Handler getByPlan() {
        return ctx -> {
            int planId = Integer.parseInt(ctx.pathParam("planId"));
            ctx.json(service.getPlanSessions(planId));
        };
    }

    // GET sessions for logged-in user
    public Handler getMySessions() {
        return ctx -> {

            UserDTO user = ctx.attribute("user");

            if (user == null) {
                throw new UnauthorizedResponse("No user");
            }

            ctx.json(service.getUserSessions(user.getUsername()));
        };
    }

    // UPDATE session
    public Handler update() {
        return ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            TrainingSessionRequestDTO dto = ctx.bodyAsClass(TrainingSessionRequestDTO.class);

            ctx.json(service.updateSession(id, dto));
        };
    }

    // DELETE session
    public Handler delete() {
        return ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            service.deleteSession(id);
            ctx.status(204);
        };
    }
}