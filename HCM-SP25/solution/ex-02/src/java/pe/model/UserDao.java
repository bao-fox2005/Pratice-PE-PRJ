/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pe.model;

import javax.net.ssl.ManagerFactoryParameters;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

/**
 *
 * @author se193234_TranGiaBao
 */
public class UserDao {
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("PE_PRJ301PU");
    
    public UserDto checkLogin(String userID, String password){
        EntityManager em = emf.createEntityManager();
        
        try {
            String jpql = "SELECT u "
                    + "FROM UserDto u "
                    + "WHERE u.userID= :userID AND u.password= :password";
            
            TypedQuery<UserDto> query = em.createQuery(jpql, UserDto.class);
            query.setParameter("userID", userID);
            query.setParameter("password", password);
            
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
}
