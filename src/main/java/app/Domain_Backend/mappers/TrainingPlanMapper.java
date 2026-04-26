package app.Domain_Backend.mappers;

import app.Domain_Backend.dtos.TrainingPlanRequestDTO;
import app.Domain_Backend.dtos.TrainingPlanResponseDTO;
import app.Domain_Backend.entities.TrainingPlan;

public class TrainingPlanMapper {

    public static TrainingPlan toEntity(TrainingPlanRequestDTO dto) {
        if (dto == null) return null;

        TrainingPlan entity = new TrainingPlan();
        entity.setName(dto.getName());
        entity.setStartDate(dto.getStartDate());
        entity.setEndDate(dto.getEndDate());

        return entity;
    }

    public static TrainingPlanResponseDTO toResponseDTO(TrainingPlan entity) {
        if (entity == null) return null;

        String username = null;

        if (entity.getUser() != null) {
            username = entity.getUser().getUserName();
        }

        return new TrainingPlanResponseDTO(
                entity.getId(),
                username,
                entity.getName(),
                entity.getStartDate(),
                entity.getEndDate()
        );
    }
}