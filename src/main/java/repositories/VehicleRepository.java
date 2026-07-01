package repositories;

import entities.Vehicle;
import jakarta.persistence.EntityManager;
import util.JpaUtil;
import java.util.List;

public class VehicleRepository {

    public void save(Vehicle vehicle) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(vehicle);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Vehicle findById(Long id) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.find(Vehicle.class, id);
        } finally {
            em.close();
        }
    }

    // Find a vehicle by its unique licence plate
    public Vehicle findByPlate(String plateNumber) {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            List<Vehicle> results = em.createQuery(
                            "SELECT v FROM Vehicle v WHERE v.plateNumber = :plate", Vehicle.class)
                    .setParameter("plate", plateNumber)
                    .getResultList();
            return results.isEmpty() ? null : results.get(0);
        } finally {
            em.close();
        }
    }

    public List<Vehicle> findAll() {
        EntityManager em = JpaUtil.createEntityManager();
        try {
            return em.createQuery("SELECT v FROM Vehicle v", Vehicle.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }


}