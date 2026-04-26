package app.AI_Backend.analytics;

import app.Domain_Backend.entities.TrainingSession;
import app.Domain_Backend.enums.Zone;

import java.util.*;
import java.util.stream.Collectors;

public class TrainingAnalytics {

    public static TrainingSummary analyze(List<TrainingSession> sessions) {

        int totalMinutes = sessions.stream()
                .mapToInt(TrainingSession::getDurationInMinutes)
                .sum();

        Map<Zone, Integer> zoneDistribution = sessions.stream()
                .collect(Collectors.groupingBy(
                        TrainingSession::getZone,
                        Collectors.summingInt(TrainingSession::getDurationInMinutes)
                ));

        double avgSessionLength = sessions.isEmpty() ? 0 :
                totalMinutes / (double) sessions.size();

        return new TrainingSummary(totalMinutes, zoneDistribution, avgSessionLength);
    }
}