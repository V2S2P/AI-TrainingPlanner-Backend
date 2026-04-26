package app.AI_Backend.analytics;

import app.Domain_Backend.enums.Zone;
import java.util.Map;

public class TrainingSummary {

    private final int totalMinutes;
    private final Map<Zone, Integer> zoneDistribution;
    private final double avgSessionLength;

    public TrainingSummary(int totalMinutes,
                           Map<Zone, Integer> zoneDistribution,
                           double avgSessionLength) {
        this.totalMinutes = totalMinutes;
        this.zoneDistribution = zoneDistribution;
        this.avgSessionLength = avgSessionLength;
    }

    public int getTotalMinutes() {
        return totalMinutes;
    }

    public Map<Zone, Integer> getZoneDistribution() {
        return zoneDistribution;
    }

    public double getAvgSessionLength() {
        return avgSessionLength;
    }
}
