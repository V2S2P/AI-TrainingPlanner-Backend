package app.Domain_Backend.controllers;

import app.Domain_Backend.entities.TrainingSegment;
import app.Domain_Backend.services.TrainingSegmentService;
import io.javalin.http.Handler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TrainingSegmentController implements IController {

    private final TrainingSegmentService service;

    // Logger til generel logging
    private static final Logger logger = LoggerFactory.getLogger(TrainingSegmentController.class);

    // Logger til debug-specifik information (kan bruges til tracing)
    private static final Logger debugLogger = LoggerFactory.getLogger("app");

    public TrainingSegmentController(TrainingSegmentService service) {
        this.service = service;
    }

    public Handler create() {
        return ctx -> {
            int sessionId = Integer.parseInt(ctx.pathParam("sessionId"));
            TrainingSegment segment = ctx.bodyAsClass(TrainingSegment.class);

            ctx.json(service.createSegment(segment, sessionId));
        };
    }

    public Handler getById() {
        return ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            ctx.json(service.getSegment(id));
        };
    }

    public Handler getAll() {
        return ctx -> ctx.json(service.getAllSegments());
    }

    public Handler update() {
        return ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            TrainingSegment segment = ctx.bodyAsClass(TrainingSegment.class);

            ctx.json(service.updateSegment(id, segment));
        };
    }

    public Handler delete() {
        return ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            service.deleteSegment(id);
            ctx.status(204);
        };
    }
}