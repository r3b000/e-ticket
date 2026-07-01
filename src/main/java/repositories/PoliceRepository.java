package repositories;

import entities.Police;
import jakarta.persistence.EntityManager;
import util.JpaUtil;
import java.util.List;

public class PoliceRepository {

    public void save(Police police) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(police);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Police findById(Long id) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.find(Police.class, id);
        } finally {
            em.close();
        }
    }

    public List<Police> findAll() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("SELECT p FROM Police p", Police.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

}