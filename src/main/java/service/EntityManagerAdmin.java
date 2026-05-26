package service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerAdmin {
    private static final String UNIDAD_PERSISTENCIA = "MATRICULA";
    private static EntityManager instance;

    public static EntityManager getInstance() {
        EntityManagerFactory emf = Persistence
                .createEntityManagerFactory(UNIDAD_PERSISTENCIA);
        return emf.createEntityManager();
    }
}
