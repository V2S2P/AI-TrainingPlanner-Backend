package app.Domain_Backend.entities;

import app.Domain_Backend.enums.Zone;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "trainingsegment")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"trainingSession"})
public class TrainingSegment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // 🔥 SESSION RELATION
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id", nullable = false)
    private TrainingSession trainingSession;

    private int durationInMinutes;

    @Enumerated(EnumType.STRING)
    private Zone zone;
}
