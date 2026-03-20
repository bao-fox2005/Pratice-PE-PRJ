/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pe.model;

import com.sun.prism.Presentable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

/**
 *
 * @author Computing Fundamental - HCM Campus
 */
public class UniversityDao {

    //-----            your code here   --------------------------------
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("PE_Prj301PU");

    public List<UniversityDto> search(String keyword) {
        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT u "
                    + "FROM UniversityDto u "
                    + "WHERE u.name like :keyword";

            TypedQuery<UniversityDto> query = em.createQuery(jpql, UniversityDto.class);
            query.setParameter("keyword", "%" + keyword + "%");

            return query.getResultList();

        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    public void delete(String id) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            UniversityDto uni = em.find(UniversityDto.class, id);

            if (uni != null) {
                em.remove(uni);
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    public void update(UniversityDto uni) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(uni);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

        } finally {
            em.close();
        }
    }

    public void add(UniversityDto uni) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(uni);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
        }
    }

    public UniversityDto findById(String id) {
        EntityManager em = emf.createEntityManager();

        return em.find(UniversityDto.class, id);

    }
}
