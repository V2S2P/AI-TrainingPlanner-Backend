package app.AI_Backend.dtos;

import app.AI_Backend.actions.AIAction;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AIResponse {

    private String message;   // human-readable explanation
    private AIAction action;  // structured suggestion
}
