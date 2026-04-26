package app.Domain_Backend.dtos;

import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TrainingPlanResponseDTO {

    private Integer id;
    private String userName;
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
}