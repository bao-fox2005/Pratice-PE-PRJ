/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pe.model;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.TypedQuery;

/**
 *
 * @author Computing Fundamental - HCM Campus
 */
public class UserDao {
    //-----            your code here   --------------------------------
    EntityManagerFactory emf = Persistence.createEntityManagerFactory("PE_Prj301PU");
    
    public UserDto checkLogin(String userID, String password){
        EntityManager em = emf.createEntityManager();
        
        try {
            String jpql = " SELECT u "
                    + " FROM UserDto u "
                    + " WHERE u.userID= :userID AND u.password= :password ";
            
            TypedQuery<UserDto> query = em.createQuery(jpql, UserDto.class);
            query.setParameter("userID", userID);
            query.setParameter("password", password);
            
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        }finally{
            em.close();
        }
        
    }
}
