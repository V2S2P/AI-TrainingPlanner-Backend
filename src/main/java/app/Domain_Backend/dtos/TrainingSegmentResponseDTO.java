package app.Domain_Backend.dtos;

import app.Domain_Backend.enums.Zone;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TrainingSegmentResponseDTO {

    private Integer id;
    private Integer sessionId;
    private int durationInMinutes;
    private Zone zone;
}