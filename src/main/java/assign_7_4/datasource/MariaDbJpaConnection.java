package assign_7_4.datasource;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class MariaDbJpaConnection {

    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("CurrencyMariaDbUnit");

    private static EntityManager em = emf.createEntityManager();

    public static EntityManager getInstance() {
        return em;
    }
}