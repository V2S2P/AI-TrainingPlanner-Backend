package app.AI_Backend.actions;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AIAction {

    private ActionType type;

    // flexible payload (you can expand later)
    private String target;
    private Integer duration;
    private String zone;
    private String date;

    // explanation from AI
    private String reasoning;

    public AIAction(ActionType type) {
        this.type = type;
    }
}
