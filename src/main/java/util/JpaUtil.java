package util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Manages the single shared EntityManagerFactory.
 *
 * EntityManagerFactory → like a connection pool. Create ONCE. Very expensive to build.
 * EntityManager        → like a single DB session. Create per operation, then close.
 */
public class JpaUtil {

    private static EntityManagerFactory emf;

    /** Returns the shared factory, creating it on the very first call. */
    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            // "e-ticket-pu" must match the name in persistence.xml exactly
            emf = Persistence.createEntityManagerFactory("e-ticket-pu");
        }
        return emf;
    }

    /** Shortcut: open a fresh EntityManager. Always call em.close() when done. */
    public static EntityManager createEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    /** Call once at the end of the app (Step 14). Closes DB connections cleanly. */
    public static void shutdown() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("✔  Hibernate shut down successfully.");
        }
    }
}