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
public class RoomForRentDao {

    //-----            your code here   --------------------------------
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("PE_Prj301PU");

    public List<RoomForRentDto> searchByKeyword(String keyword) {

        EntityManager em = emf.createEntityManager();

        try {
            String jpql = "SELECT r "
                    + "FROM RoomForRentDto r "
                    + "WHERE r.location LIKE :keyword AND r.status != -2";

            TypedQuery<RoomForRentDto> query = em.createQuery(jpql, RoomForRentDto.class);
            query.setParameter("keyword", "%" + keyword + "%");
            return query.getResultList();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    public boolean deleteRoom(int roomId) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            RoomForRentDto room = em.find(RoomForRentDto.class, roomId);
            if (room != null) {
                room.setStatus(-2);
                em.merge(room);
            }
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
    
    public boolean addRoom(RoomForRentDto newRoom) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // Lệnh Persist: Thêm mới tinh vào DB
            em.persist(newRoom); 
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback(); // Có lỗi thì quay xe, không lưu nữa
            }
            return false;
        } finally {
            em.close();
        }
    }
    
    public boolean hardDeleteRoom(int roomId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // 1. Phải tìm thấy nó trước
            RoomForRentDto room = em.find(RoomForRentDto.class, roomId);
            
            if (room != null) {
                // 2. Lệnh Remove: Tiễn ẻm đi xa mãi mãi
                em.remove(room); 
            }
            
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
    
    public RoomForRentDto getRoomById(int id) {
        EntityManager em = emf.createEntityManager();
        try {
            // Lệnh find: Tìm entity RoomForRentDto có khóa chính là id
            return em.find(RoomForRentDto.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

    // Hàm cập nhật (lưu đè) thông tin phòng trọ
    public boolean updateRoom(RoomForRentDto room) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            
            // Lệnh merge: Ghi đè đối tượng đã bị thay đổi xuống Database
            em.merge(room); 
            
            em.getTransaction().commit();
            return true;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback(); // Có lỗi thì quay xe
            }
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }
    
    // Hàm xóa vĩnh viễn khỏi Database
    public boolean deleteRoomPermanently(int roomId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            // 1. Tìm phòng cần xóa
            RoomForRentDto room = em.find(RoomForRentDto.class, roomId);
            if (room != null) {
                // 2. Dùng lệnh remove để xóa thật sự
                em.remove(room);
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
