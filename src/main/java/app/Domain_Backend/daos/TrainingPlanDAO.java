package app.Domain_Backend.daos;

import app.Domain_Backend.entities.TrainingPlan;
import app.Domain_Backend.entities.User;
import app.Domain_Backend.exceptions.ApiException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class TrainingPlanDAO implements IDAO<TrainingPlan, Integer> {

    private final EntityManagerFactory emf;

    public TrainingPlanDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }
/*
    public TrainingPlan create(TrainingPlan plan, String username) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            User user = em.find(User.class, username);
            if (user == null) throw new ApiException(404, "User not found");

            plan.setUser(user);
            user.getTrainingPlans().add(plan);

            em.persist(plan);

            em.getTransaction().commit();
            return plan;

        } catch (Exception ex) {
            throw new ApiException(500, "TrainingPlan not created");
        }
    }

 */

    @Override
    public TrainingPlan create(TrainingPlan plan) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(plan);
            em.getTransaction().commit();
            return plan;
        }
    }

    @Override
    public TrainingPlan getById(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.find(TrainingPlan.class, id);
        }
    }

    public List<TrainingPlan> getByUser(String username) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                            "SELECT p FROM TrainingPlan p WHERE p.user.userName = :username",
                            TrainingPlan.class)
                    .setParameter("username", username)
                    .getResultList();
        }
    }

    @Override
    public List<TrainingPlan> getAll() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT p FROM TrainingPlan p", TrainingPlan.class)
                    .getResultList();
        }
    }

    @Override
    public TrainingPlan update(int id, TrainingPlan plan) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            TrainingPlan found = em.find(TrainingPlan.class, id);
            if (found == null) throw new ApiException(404, "Plan not found");

            found.setName(plan.getName());
            found.setStartDate(plan.getStartDate());
            found.setEndDate(plan.getEndDate());

            em.getTransaction().commit();
            return found;
        }
    }

    @Override
    public void deleteById(int id) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();

            TrainingPlan found = em.find(TrainingPlan.class, id);
            if (found == null) throw new ApiException(404, "Plan not found");

            em.remove(found);

            em.getTransaction().commit();
        }
    }
}