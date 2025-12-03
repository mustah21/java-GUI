package java7_3.Dao;

import java7_3.Entity.Currencies;

import java.util.List;


import jakarta.persistence.EntityManager;
import java7_3.Datasource.MariaDbJpaConnection;


public class CurrencyDao {

    public void persist(Currencies currency) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }

    public List<String> getAllAbbreviations() {
        EntityManager em = MariaDbJpaConnection.getInstance();
        List<String> abbreviations = em.createQuery("select c.abbreviation from Currencies c", String.class).getResultList();
        return abbreviations;
    }

    public double getRate(String abbreviation) {
        EntityManager em = MariaDbJpaConnection.getInstance();

        try {
            Double rate = em.createQuery(
                            "select c.rate from Currencies c where c.abbreviation = :abbr", Double.class)
                    .setParameter("abbr", abbreviation)
                    .getSingleResult();

            return rate;

        } catch (jakarta.persistence.NoResultException e) {
            System.err.println("Currency not found for abbreviation: " + abbreviation);
            return 0.0;
        }
    }

}
