package assign_7_4.dao;

import assign_7_4.datasource.MariaDbJpaConnection;
import assign_7_4.entity.Currency;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CurrencyDao {

    public List<Currency> findAll() {
        EntityManager em = MariaDbJpaConnection.getInstance();

        return em.createQuery("SELECT c FROM Currency c", Currency.class)
                .getResultList();
    }

    public void persist(Currency currency) {
        EntityManager em = MariaDbJpaConnection.getInstance();

        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }
}