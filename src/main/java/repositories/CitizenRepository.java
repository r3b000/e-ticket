package repositories;

import entities.Citizen;
import jakarta.persistence.EntityManager;
import util.JpaUtil;
import java.util.List;

public class CitizenRepository {


    public void save(Citizen citizen) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(citizen);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Citizen findById(Long id) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.find(Citizen.class, id);
        } finally {
            em.close();
        }
    }

    public List<Citizen> findAll() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("SELECT c FROM Citizen c", Citizen.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }


}