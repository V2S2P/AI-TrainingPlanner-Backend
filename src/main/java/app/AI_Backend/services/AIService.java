package app.AI_Backend.services;

import app.AI_Backend.actions.AIActionValidator;
import app.AI_Backend.actions.ActionType;
import app.AI_Backend.dtos.AIResponse;
import app.AI_Backend.llm.LLMClient;
import app.Domain_Backend.dtos.TrainingSessionResponseDTO;
import app.Domain_Backend.entities.TrainingSession;
import app.Domain_Backend.enums.Zone;
import app.Domain_Backend.services.TrainingSessionService;
import app.AI_Backend.analytics.TrainingAnalytics;
import app.AI_Backend.analytics.TrainingSummary;
import app.AI_Backend.actions.AIAction;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

public class AIService {

    private final TrainingSessionService sessionService;
    private final LLMClient llmClient;

    public AIService(TrainingSessionService sessionService) {
        this.sessionService = sessionService;
        this.llmClient = new LLMClient();
    }

    public AIResponse chat(String username, String question) {

            // ✅ ENTITY DATA (not DTOs)
            List<TrainingSession> sessions =
                    sessionService.getUserSessionsEntity(username);

            TrainingSummary summary = TrainingAnalytics.analyze(sessions);

            String context = buildContext(summary);

            String prompt = """
You are an AI training coach.

Return JSON only.

TRAINING DATA:
%s

QUESTION:
%s
""".formatted(context, question);

            String raw = llmClient.callLLM(prompt);

            try {
                AIAction action = parseAction(raw);
                action = AIActionValidator.validate(action);

                return new AIResponse(
                        action.getReasoning() != null
                                ? action.getReasoning()
                                : "No explanation provided.",
                        action
                );

            } catch (Exception e) {
                return new AIResponse(
                        "Failed to parse AI response: " + e.getMessage(),
                        new AIAction(ActionType.NONE)
                );
            }
        }

    private String buildContext(TrainingSummary summary) {

        return """
Training Summary:

- Total training time: %d minutes
- Average session length: %.1f minutes

- Zone distribution:
%s

Interpretation guidelines:
- Too much Zone 4-5 = risk of overtraining
- Too little Zone 2 = weak aerobic base
- Balanced training = mostly Zone 2 with some high intensity
"""
                .formatted(
                        summary.getTotalMinutes(),
                        summary.getAvgSessionLength(),
                        summary.getZoneDistribution()
                );
    }
    private AIAction parseAction(String json) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(json, AIAction.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse AI response: " + json);
        }
    }
    private void executeAction(AIAction action, String username) {

        if (action.getType() == null || action.getType() == ActionType.NONE) {
            return;
        }

        switch (action.getType()) {

            case ADD_SESSION -> {
                // Example: create new session

                // You’ll need:
                // - date parsing
                // - zone enum conversion

                System.out.println("AI wants to add session: " + action);
            }

            case ADJUST_INTENSITY -> {
                System.out.println("AI suggests intensity adjustment");
            }

            case ADD_REST_DAY -> {
                System.out.println("AI suggests rest day");
            }

            default -> System.out.println("Unhandled action: " + action);
        }
    }
    private void handleAddSession(AIAction action, String username) {

        if (action.getDuration() == null || action.getZone() == null) {
            throw new RuntimeException("Invalid action data");
        }

        Zone zone = Zone.valueOf(action.getZone());
        LocalDateTime date = LocalDate.parse(action.getDate()).atStartOfDay();

        TrainingSession session = new TrainingSession();
        session.setDateTime(date);
        session.setDurationInMinutes(action.getDuration());
        session.setZone(zone);
        session.setTitle("AI Suggested Session");
        session.setNotes(action.getReasoning());

        sessionService.createSessionForAI(session, username);
    }
    private void handleRestDay(AIAction action, String username) {

        LocalDateTime date = LocalDate.parse(action.getDate()).atStartOfDay();

        TrainingSession session = new TrainingSession();
        session.setDateTime(date);
        session.setDurationInMinutes(0);
        session.setZone(Zone.REST);
        session.setTitle("Rest Day (AI Suggested)");
        session.setNotes(action.getReasoning());

        sessionService.createSessionForAI(session, username);
    }
    private void handleAdjustIntensity(AIAction action, String username) {

        // ✅ ENTITY LIST
        List<TrainingSession> sessions =
                sessionService.getUserSessionsEntity(username);

        if (sessions.isEmpty()) return;

        List<TrainingSession> recent = sessions.stream()
                .sorted(Comparator.comparing(TrainingSession::getDateTime).reversed())
                .limit(3)
                .toList();

        for (TrainingSession session : recent) {

            if (session.getZone() != null) {

                switch (session.getZone()) {
                    case ZONE5 -> session.setZone(Zone.ZONE4);
                    case ZONE4 -> session.setZone(Zone.ZONE3);
                    case ZONE3 -> session.setZone(Zone.ZONE2);
                    case ZONE2 -> session.setZone(Zone.ZONE1);
                    case ZONE1 -> session.setZone(Zone.REST);
                    default -> {}
                }
            }

            session.setNotes("Adjusted by AI: " + action.getReasoning());

            // ⚠️ IMPORTANT: this should now be ENTITY update method
            sessionService.updateSessionEntity(session);
        }
    }

    public void executeConfirmedAction(AIAction action, String username) {

        if (action == null || action.getType() == null) {
            throw new RuntimeException("Invalid action data");
        }

        switch (action.getType()) {

            case NONE -> {
                // No action needed
            }

            case ADD_SESSION -> handleAddSession(action, username);

            case ADD_REST_DAY -> handleRestDay(action, username);

            case ADJUST_INTENSITY -> handleAdjustIntensity(action, username);

            default -> throw new RuntimeException("Unsupported action: " + action.getType());
        }
    }
}
