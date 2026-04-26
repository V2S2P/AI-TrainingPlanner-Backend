package app.AI_Backend.actions;

import app.AI_Backend.actions.AIAction;
import app.AI_Backend.actions.ActionType;
import app.Domain_Backend.enums.Zone;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class AIActionValidator {

    public static AIAction validate(AIAction action) {

        if (action == null) {
            throw new RuntimeException("AI returned null action");
        }

        if (action.getType() == null) {
            throw new RuntimeException("Missing action type");
        }

        return switch (action.getType()) {

            case NONE -> action;

            case ADD_SESSION -> validateAddSession(action);

            case ADD_REST_DAY -> validateRestDay(action);

            case ADJUST_INTENSITY -> validateAdjustIntensity(action);

            default -> throw new RuntimeException("Unsupported action type: " + action.getType());
        };
    }

    // =========================
    // ADD SESSION
    // =========================
    private static AIAction validateAddSession(AIAction action) {

        if (action.getDuration() == null || action.getDuration() <= 0) {
            throw new RuntimeException("Invalid duration");
        }

        if (action.getDuration() > 300) { // 5 hours max
            action.setDuration(300);
            throw new RuntimeException("Duration too large, setting to max of 300 minutes");
        }

        // Normalize zone
        if (action.getZone() == null) {
            throw new RuntimeException("Zone required");
        }

        try {
            Zone.valueOf(action.getZone().toUpperCase());
        } catch (Exception e) {
            throw new RuntimeException("Invalid zone: " + action.getZone());
        }

        // Validate date
        validateDate(action.getDate());

        return action;
    }

    // =========================
    // REST DAY
    // =========================
    private static AIAction validateRestDay(AIAction action) {
        validateDate(action.getDate());
        return action;
    }

    // =========================
    // ADJUST INTENSITY
    // =========================
    private static AIAction validateAdjustIntensity(AIAction action) {
        // No strict fields required for now
        return action;
    }

    // =========================
    // DATE VALIDATION
    // =========================
    private static void validateDate(String dateStr) {

        if (dateStr == null) {
            throw new RuntimeException("Date is required");
        }

        try {
            LocalDate date = LocalDate.parse(dateStr);

            if (date.isBefore(LocalDate.now().minusDays(1))) {
                throw new RuntimeException("Date is in the past");
            }

            if (date.isAfter(LocalDate.now().plusMonths(6))) {
                throw new RuntimeException("Date too far in future");
            }

        } catch (DateTimeParseException e) {
            throw new RuntimeException("Invalid date format (expected yyyy-MM-dd)");
        }
    }
}