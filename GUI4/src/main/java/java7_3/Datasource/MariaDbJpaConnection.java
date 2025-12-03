package java7_3.Datasource;

import jakarta.persistence.*;


public class MariaDbJpaConnection {

    private static EntityManagerFactory emf;
    private static EntityManager em;

    public static EntityManager getInstance() {
        if (em == null) {
            if (emf == null) {
                try {
                    emf = Persistence.createEntityManagerFactory("CurrencyMariaDbUnit");
                } catch (Exception e) {
                    System.err.println("FATAL: Could not initialize EntityManagerFactory.");
                    e.printStackTrace(); // idk what the fck is happening here
                }
            } else {
                em = emf.createEntityManager();
            }
            if (emf != null) {
                em = emf.createEntityManager();
            }
        }
        return em;
    }

}
