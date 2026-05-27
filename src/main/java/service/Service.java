package service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.UUID;

public class Service implements IService {

    @Override
    public <T> List<T> findAll(String nameQuery, Class<T> clazz) {
        EntityManager em = EntityManagerAdmin.getInstance();
        try{
            TypedQuery<T> query = em.createNamedQuery(nameQuery, clazz);
            return query.getResultList();
        }
        catch(Exception e){
            e.printStackTrace();
        }
        finally {
            em.close();
        }
        return List.of();
    }

    @Override
    public <T> T findById(UUID id, Class<T> clazz) {
        EntityManager em = EntityManagerAdmin.getInstance();
        try{
            T entity = em.find(clazz, id);
            return entity;
        }
        catch(Exception e){
            e.printStackTrace();
        }
        finally {
            em.close();
        }
        return null;
    }

    @Override
    public <T> void insert(T entity) {
        EntityManager em = EntityManagerAdmin.getInstance();
        try{
            em.getTransaction().begin();
            em.persist(entity);
            em.getTransaction().commit();
        }
        catch(Exception e){
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
        finally {
            em.close();
        }
    }

    @Override
    public <T> void update(T entity) {
        EntityManager em = EntityManagerAdmin.getInstance();
        try{
            em.getTransaction().begin();
            em.merge(entity);
            em.getTransaction().commit();
        }
        catch(Exception e){
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
        finally {
            em.close();
        }
    }

    @Override
    public <T> void delete(T entity) {
        EntityManager em = EntityManagerAdmin.getInstance();
        try{
            em.getTransaction().begin();
            if (!em.contains(entity)) {
                entity = em.merge(entity);
            }
            em.remove(entity);
            em.getTransaction().commit();
        }
        catch(Exception e){
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        }
        finally {
            em.close();
        }
    }
}
