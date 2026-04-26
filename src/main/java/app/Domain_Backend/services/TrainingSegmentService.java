package app.Domain_Backend.services;

import app.Domain_Backend.daos.TrainingSegmentDAO;
import app.Domain_Backend.entities.TrainingSegment;

import java.util.List;

public class TrainingSegmentService {
    private TrainingSegmentDAO trainingSegmentDAO;
    public TrainingSegmentService (TrainingSegmentDAO trainingSegmentDAO) {
        this.trainingSegmentDAO = trainingSegmentDAO;
    }

    public TrainingSegment createSegment(TrainingSegment segment, int sessionId) {
        return trainingSegmentDAO.create(segment, sessionId);
    }

    public TrainingSegment getSegment(int id) {
        return trainingSegmentDAO.getById(id);
    }

    public List<TrainingSegment> getAllSegments() {
        return trainingSegmentDAO.getAll();
    }

    public TrainingSegment updateSegment(int id, TrainingSegment segment) {
        return trainingSegmentDAO.update(id, segment);
    }

    public void deleteSegment(int id) {
        trainingSegmentDAO.deleteById(id);
    }
}
