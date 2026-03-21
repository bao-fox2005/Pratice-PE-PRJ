/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pe.model;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

/**
 *
 * @author Computing Fundamental - HCM Campus
 */
public class FashionDao {

    //-----            your code here   --------------------------------
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("PE_Prj301PU");

    public List<FashionDto> searchByKeyword(String keyword) {

        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT f "
                    + "FROM FashionDto f "
                    + "WHERE f.name LIKE :keyword";

            TypedQuery<FashionDto> query = em.createQuery(jpql, FashionDto.class);
            query.setParameter("keyword", "%" + keyword + "%");
            return query.getResultList();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    public FashionDto getFashionById(String id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(FashionDto.class, id);
        } finally {
            em.close();
        }
    }

    public boolean updateFashion(FashionDto fashion) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(fashion); // Lệnh merge sẽ cập nhật dữ liệu
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return false;
        } finally {
            em.close();
        }
    }

    public boolean deleteFashion(String id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // 1. Tìm sản phẩm lên
            FashionDto fashion = em.find(FashionDto.class, id);
            if (fashion != null) {
                // 2. Chém bay màu
                em.remove(fashion);
            }
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }
}
