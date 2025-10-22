package services.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import services.interfaces.ICRUD;
import util.JPAConexion;

import java.util.List;

public class MyDao implements ICRUD {
    @Override
    public <T> List<T> getAll(String nameQuery, Class<T> clazz) {
        // Implementation here
        EntityManager em = JPAConexion.getEntityManager();

        try {
            TypedQuery<T> query = em.createNamedQuery(nameQuery, clazz);
            return query.getResultList();
        }catch(Exception ex) {ex.printStackTrace();}

        finally {em.close();}
    }
}
