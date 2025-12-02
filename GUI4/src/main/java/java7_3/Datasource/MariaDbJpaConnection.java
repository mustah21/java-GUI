package java7_3.Datasource;

import jakarta.persistence.*;


public class MariaDbJpaConnection {

    private static EntityManagerFactory emf;
    private static EntityManager em;

    public static EntityManager getInstance() {
        if (em == null) {
            if (emf == null) {
                emf = Persistence.createEntityManagerFactory("CurrencyMariaDbUnit");
            } else {
                em = emf.createEntityManager();
            }
        }
        return em;
    }

}
