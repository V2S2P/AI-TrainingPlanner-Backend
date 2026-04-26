package app.Domain_Backend.mappers;

import app.Domain_Backend.dtos.TrainingSessionRequestDTO;
import app.Domain_Backend.dtos.TrainingSessionResponseDTO;
import app.Domain_Backend.entities.TrainingSession;

public class TrainingSessionMapper {

    public static TrainingSession toEntity(TrainingSessionRequestDTO dto) {
        if (dto == null) return null;

        TrainingSession entity = new TrainingSession();
        entity.setDateTime(dto.getDateTime());
        entity.setDurationInMinutes(dto.getDurationInMinutes());
        entity.setExerciseType(dto.getExerciseType());
        entity.setZone(dto.getZone());
        entity.setTitle(dto.getTitle());
        entity.setNotes(dto.getNotes());

        return entity;
    }

    public static TrainingSessionResponseDTO toResponseDTO(TrainingSession entity) {
        if (entity == null) return null;

        return new TrainingSessionResponseDTO(
                entity.getId(),
                entity.getUser() != null ? entity.getUser().getUserName() : null,
                entity.getDateTime(),
                entity.getDurationInMinutes(),
                entity.getExerciseType(),
                entity.getZone(),
                entity.getTitle(),
                entity.getNotes()
        );
    }
}