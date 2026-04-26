package app.Domain_Backend.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trainingplan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = {"user", "sessions"})
public class TrainingPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // 🔥 USER RELATION
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String name;
    private LocalDate startDate;
    private LocalDate endDate;

    // 🔥 SESSIONS RELATION
    @OneToMany(mappedBy = "trainingPlan", cascade = CascadeType.ALL)
    private List<TrainingSession> sessions = new ArrayList<>();

    // Helper
    public void addSession(TrainingSession session) {
        sessions.add(session);
        session.setTrainingPlan(this);
    }
}