package assign_7_4.dao;

import assign_7_4.datasource.MariaDbJpaConnection;
import assign_7_4.entity.Transaction;
import jakarta.persistence.EntityManager;

public class TransactionDao {

    public void persist(Transaction transaction) {
        EntityManager em = MariaDbJpaConnection.getInstance();

        em.getTransaction().begin();
        em.persist(transaction);
        em.getTransaction().commit();
    }
}