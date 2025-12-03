package java7_4.Dao;

import jakarta.persistence.EntityManager;
import java7_4.Datasource.MariaDbJpaConnection;
import java7_4.Entity.Transaction;


public class TransactionDao {


    public TransactionDao() {
    }

    public void persist(Transaction transaction) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(transaction);
        em.getTransaction().commit();
    }
    public Transaction find(int id) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        return em.find(Transaction.class, id);
    }
}
