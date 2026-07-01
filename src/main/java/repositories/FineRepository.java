package repositories;

import entities.Fine;
import jakarta.persistence.EntityManager;
import util.JpaUtil;
import java.util.List;

public class FineRepository {


    public void save(Fine fine) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(fine);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }

    }


    public Fine findById(Long id) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.find(Fine.class, id);
        } finally {
            em.close();
        }
    }

    public List<Fine> findAll() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery(
                    "SELECT f FROM Fine f JOIN FETCH f.vehicle JOIN FETCH f.officer",
                    Fine.class).getResultList();
        } finally {
            em.close();
        }
    }

    public List<Fine> findByPlateNumber(String plateNumber) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery(
                            "SELECT f FROM Fine f JOIN FETCH f.vehicle v " +
                                    "WHERE v.plateNumber = :plate", Fine.class)
                    .setParameter("plate", plateNumber)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Fine> findByCitizenId(Long citizenId) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery(
                            "SELECT f FROM Fine f JOIN FETCH f.vehicle v " +
                                    "WHERE v.citizen.id = :cid", Fine.class)
                    .setParameter("cid", citizenId)
                    .getResultList();
        } finally {
            em.close();
        }
    }


    public Fine update(Fine fine) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            em.getTransaction().begin();
            Fine merged = em.merge(fine);
            em.getTransaction().commit();
            return merged;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}