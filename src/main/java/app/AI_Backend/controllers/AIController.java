package app.AI_Backend.controllers;

import app.AI_Backend.actions.AIAction;
import app.AI_Backend.actions.AIActionValidator;
import app.AI_Backend.services.AIService;
import io.javalin.http.Handler;

import java.util.Map;

public class AIController {

    private final AIService aiService;

    public AIController(AIService aiService) {
        this.aiService = aiService;
    }

    public Handler chat() {
        return ctx -> {
            String question = ctx.body();
            String username = ctx.attribute("username"); // or session

            var response = aiService.chat(username, question);

            ctx.json(response);
        };
    }
    public Handler execute() {
        return ctx -> {
            String username = ctx.attribute("username");

            AIAction action = ctx.bodyAsClass(AIAction.class);

            aiService.executeConfirmedAction(action, username);

            ctx.result("Action executed");
        };
    }
    public Handler confirm() {
        return ctx -> {
            String username = ctx.attribute("username");

            AIAction action = ctx.bodyAsClass(AIAction.class);

            //Validate again
            action = AIActionValidator.validate(action);

            aiService.executeConfirmedAction(action, username);

            ctx.json(Map.of("status", "executed"));
        };
    }
}
