package app.Domain_Backend.daos;

import app.Domain_Backend.entities.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class UserDAO {
    private final EntityManagerFactory emf;
    public UserDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public User findByUsername(String username) {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery(
                            "SELECT u FROM User u WHERE u.userName = :username",
                            User.class
                    )
                    .setParameter("username", username)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        }
    }
}
