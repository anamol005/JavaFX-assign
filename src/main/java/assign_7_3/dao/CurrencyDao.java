package assign_7_3.dao;

import assign_7_3.entity.Currency;
import assign_7_3.datasource.MariaDbJpaConnection;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CurrencyDao {

    public Currency find(String abbreviation) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        Currency currency = em.find(Currency.class, abbreviation);
        return currency;
    }

    public List<Currency> findAll() {
        EntityManager em = MariaDbJpaConnection.getInstance();
        List<Currency> currencies = em.createQuery("select c from Currency c", Currency.class).getResultList();
        return currencies;
    }

    public void persist(Currency currency) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }
}
