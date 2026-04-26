package app.Domain_Backend.daos;

import app.Domain_Backend.entities.TrainingPlan;
import app.Domain_Backend.entities.TrainingSession;
import app.Domain_Backend.entities.User;
import app.Domain_Backend.exceptions.ApiException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class TrainingSessionDAO implements IDAO<TrainingSession, Integer> {

    private final EntityManagerFactory emf;

    public TrainingSessionDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public TrainingSession create(TrainingSession session, int planId) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            TrainingPlan plan = em.find(TrainingPlan.class, planId);
            if (plan == null) throw new ApiException(404, "Plan not found");

            session.setTrainingPlan(plan);
            plan.getSessions().add(session);

            em.persist(session);

            em.getTransaction().commit();
            return session;

        } catch (Exception ex) {
            throw new ApiException(500, "Session not created");
        }
    }

    @Override
    public TrainingSession create(TrainingSession session) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(session);
            em.getTransaction().commit();
            return session;
        }
    }

    @Override
    public TrainingSession getById(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(TrainingSession.class, id);
        }
    }

    public List<TrainingSession> getByUser(String username) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                            "SELECT s FROM TrainingSession s WHERE s.user.userName = :username",
                            TrainingSession.class)
                    .setParameter("username", username)
                    .getResultList();
        }
    }

    public List<TrainingSession> getByPlan(int planId) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                            "SELECT s FROM TrainingSession s WHERE s.trainingPlan.id = :planId",
                            TrainingSession.class)
                    .setParameter("planId", planId)
                    .getResultList();
        }
    }

    @Override
    public List<TrainingSession> getAll() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT s FROM TrainingSession s", TrainingSession.class)
                    .getResultList();
        }
    }

    @Override
    public TrainingSession update(int id, TrainingSession session) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            TrainingSession found = em.find(TrainingSession.class, id);
            if (found == null) throw new ApiException(404, "Session not found");

            found.setDateTime(session.getDateTime());
            found.setDurationInMinutes(session.getDurationInMinutes());
            found.setExerciseType(session.getExerciseType());
            found.setZone(session.getZone());
            found.setTitle(session.getTitle());
            found.setNotes(session.getNotes());

            em.getTransaction().commit();
            return found;
        }
    }

    @Override
    public void deleteById(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            TrainingSession found = em.find(TrainingSession.class, id);
            if (found == null) throw new ApiException(404, "Session not found");

            em.remove(found);

            em.getTransaction().commit();
        }
    }

    public TrainingSession createForUser(String username, TrainingSession session) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            User user = em.find(User.class, username);
            if (user == null) throw new ApiException(404, "User not found");

            session.setUser(user);
            em.persist(session);

            em.getTransaction().commit();
            return session;

        } catch (Exception ex) {
            throw new ApiException(500, "Session not created: " + ex.getMessage());
        }
    }
    public User findByUsername(String username) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(User.class, username);
        }
    }

}