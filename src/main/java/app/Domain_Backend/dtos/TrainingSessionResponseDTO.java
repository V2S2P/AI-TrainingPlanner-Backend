package app.Domain_Backend.dtos;

import app.Domain_Backend.enums.Exercise;
import app.Domain_Backend.enums.Zone;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TrainingSessionResponseDTO {

    private Integer id;
    private String username;
    private LocalDateTime dateTime;
    private int durationInMinutes;
    private Exercise exerciseType;
    private Zone zone;
    private String title;
    private String notes;
}