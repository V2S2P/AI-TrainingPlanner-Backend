package app.Domain_Backend.services;

import app.Domain_Backend.daos.TrainingSessionDAO;
import app.Domain_Backend.entities.TrainingSession;
import app.Domain_Backend.enums.Zone;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrainingAnalyticsService {

    private final TrainingSessionDAO sessionDAO;

    public TrainingAnalyticsService(TrainingSessionDAO sessionDAO) {
        this.sessionDAO = sessionDAO;
    }

    public TrainingSummary getUserSummary(String username) {

        List<TrainingSession> sessions = sessionDAO.getByUser(username);

        int totalMinutes = 0;

        Map<Zone, Integer> zoneDistribution = new HashMap<>();

        for (TrainingSession s : sessions) {
            totalMinutes += s.getDurationInMinutes();

            zoneDistribution.merge(
                    s.getZone(),
                    s.getDurationInMinutes(),
                    Integer::sum
            );
        }

        return new TrainingSummary(totalMinutes, zoneDistribution, sessions.size());
    }

    // 🔥 AI-ready structure
    public static class TrainingSummary {
        public int totalMinutes;
        public Map<Zone, Integer> zoneDistribution;
        public int sessionCount;

        public TrainingSummary(int totalMinutes, Map<Zone, Integer> zoneDistribution, int sessionCount) {
            this.totalMinutes = totalMinutes;
            this.zoneDistribution = zoneDistribution;
            this.sessionCount = sessionCount;
        }
    }
}