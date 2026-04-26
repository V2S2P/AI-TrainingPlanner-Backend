package app.Domain_Backend.entities;

import app.Domain_Backend.enums.Exercise;
import app.Domain_Backend.enums.Zone;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trainingsession")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"user", "trainingPlan", "segments"})
public class TrainingSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // 🔥 USER (owner)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // 🔥 PLAN RELATION
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "training_plan_id")
    private TrainingPlan trainingPlan;

    private LocalDateTime dateTime;
    private int durationInMinutes;

    @Enumerated(EnumType.STRING)
    private Exercise exerciseType;

    @Enumerated(EnumType.STRING)
    private Zone zone;

    private String title;
    private String notes;

    // 🔥 SEGMENTS RELATION
    @OneToMany(mappedBy = "trainingSession", cascade = CascadeType.ALL)
    private List<TrainingSegment> segments = new ArrayList<>();

    // Helper
    public void addSegment(TrainingSegment segment) {
        segments.add(segment);
        segment.setTrainingSession(this);
    }
}
