package app.Domain_Backend.mappers;

import app.Domain_Backend.dtos.TrainingSegmentRequestDTO;
import app.Domain_Backend.dtos.TrainingSegmentResponseDTO;
import app.Domain_Backend.entities.TrainingSegment;

public class TrainingSegmentMapper {

    public static TrainingSegment toEntity(TrainingSegmentRequestDTO dto) {
        if (dto == null) return null;

        TrainingSegment entity = new TrainingSegment();
        entity.setId(dto.getSessionId());
        entity.setDurationInMinutes(dto.getDurationInMinutes());
        entity.setZone(dto.getZone());

        return entity;
    }

    public static TrainingSegmentResponseDTO toResponseDTO(TrainingSegment entity) {
        if (entity == null) return null;

        return new TrainingSegmentResponseDTO(
                entity.getId(),
                entity.getId(),
                entity.getDurationInMinutes(),
                entity.getZone()
        );
    }
}