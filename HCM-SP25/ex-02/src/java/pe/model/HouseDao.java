/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.model;

import java.util.List;
import javax.persistence.Entity;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.PrePersist;
import javax.persistence.TypedQuery;

/**
 *
 * @author se193234_TranGiaBao
 */
public class HouseDao {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("PE_PRJ301PU");
    
    public List<HouseDto> searchByName(String keyword){
        EntityManager em = emf.createEntityManager();
        
        try {
            String jpql = "SELECT h "
                    + "FROM HouseDto h "
                    + "WHERE h.name LIKE :keyword";
            
            TypedQuery<HouseDto> query = em.createQuery(jpql, HouseDto.class);
            
            query.setParameter("keyword","%" + keyword + "%");
            return query.getResultList();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
    
    public void delete(String id){
        EntityManager em = emf.createEntityManager();
        
        try {
            em.getTransaction().begin();
            
            HouseDto h = em.find(HouseDto.class, id);
            
            if (h != null) {
                h.setStatus(false);
                em.merge(h);
            }
            
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
