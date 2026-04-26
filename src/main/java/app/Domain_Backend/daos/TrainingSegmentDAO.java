package app.Domain_Backend.daos;

import app.Domain_Backend.entities.TrainingSegment;
import app.Domain_Backend.entities.TrainingSession;
import app.Domain_Backend.exceptions.ApiException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class TrainingSegmentDAO implements IDAO<TrainingSegment, Integer> {

    private final EntityManagerFactory emf;

    public TrainingSegmentDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public TrainingSegment create(TrainingSegment segment, int sessionId) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            TrainingSession session = em.find(TrainingSession.class, sessionId);
            if (session == null) throw new ApiException(404, "Session not found");

            segment.setTrainingSession(session);
            session.getSegments().add(segment);

            em.persist(segment);

            em.getTransaction().commit();
            return segment;

        } catch (Exception ex) {
            throw new ApiException(500, "Segment not created");
        }
    }

    @Override
    public TrainingSegment create(TrainingSegment segment) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(segment);
            em.getTransaction().commit();
            return segment;
        }
    }

    @Override
    public TrainingSegment getById(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(TrainingSegment.class, id);
        }
    }

    @Override
    public List<TrainingSegment> getAll() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT s FROM TrainingSegment s", TrainingSegment.class)
                    .getResultList();
        }
    }

    @Override
    public TrainingSegment update(int id, TrainingSegment segment) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            TrainingSegment found = em.find(TrainingSegment.class, id);
            if (found == null) throw new ApiException(404, "Segment not found");

            found.setDurationInMinutes(segment.getDurationInMinutes());
            found.setZone(segment.getZone());

            em.getTransaction().commit();
            return found;
        }
    }

    @Override
    public void deleteById(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            TrainingSegment found = em.find(TrainingSegment.class, id);
            if (found == null) throw new ApiException(404, "Segment not found");

            em.remove(found);

            em.getTransaction().commit();
        }
    }
}