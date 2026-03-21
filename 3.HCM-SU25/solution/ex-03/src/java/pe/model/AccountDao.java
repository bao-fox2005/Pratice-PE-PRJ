/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.model;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

/**
 *
 * @author se193234_TranGiaBao
 */
public class AccountDao {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("PE_Prj301PU");

    public AccountDto checkLogin(String username, String password) {
        EntityManager em = emf.createEntityManager();

        try {
            String spql = "SELECT a "
                    + "FROM AccountDto a "
                    + "WHERE a.username= :username AND a.password= :password";
            TypedQuery<AccountDto> query = em.createQuery(spql, AccountDto.class);
            query.setParameter("username", username);
            query.setParameter("password", password);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    public boolean checkDuplicateUsername(String username) {
        EntityManager em = emf.createEntityManager();

        try {
            AccountDto account = em.find(AccountDto.class, username);
            return account != null;
        } finally {
            em.close();
        }


    }

    public boolean addAccount(AccountDto account) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(account);
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return false;
        }finally{
            em.close();
        }
       
    }
    
    // Lấy danh sách tài khoản theo trạng thái (status: true/false) và loại trừ username đang đăng nhập
    public java.util.List<AccountDto> getAccountsByStatus(boolean status, String currentUsername) {
        EntityManager em = emf.createEntityManager();
        try {
            String jpql = "SELECT a FROM AccountDto a WHERE a.status = :status AND a.username != :currentUsername";
            TypedQuery<AccountDto> query = em.createQuery(jpql, AccountDto.class);
            query.setParameter("status", status);
            query.setParameter("currentUsername", currentUsername);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // Cập nhật trạng thái (Khóa hoặc Mở khóa)
    public boolean updateStatus(String username, boolean newStatus) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            AccountDto acc = em.find(AccountDto.class, username);
            if (acc != null) {
                acc.setStatus(newStatus);
                em.merge(acc);
            }
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            return false;
        } finally {
            em.close();
        }
    }
}
