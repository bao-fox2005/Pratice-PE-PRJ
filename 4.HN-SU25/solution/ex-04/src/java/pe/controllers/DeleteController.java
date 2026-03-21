/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package pe.controllers;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import pe.model.RoomForRentDao;

/**
 *
 * @author se193234_TranGiaBao
 */
@WebServlet(name = "DeleteController", urlPatterns = {"/DeleteController"})
public class DeleteController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        try {
            // Lấy ID phòng cần xóa từ nút bấm
            int id = Integer.parseInt(request.getParameter("id"));

            RoomForRentDao dao = new RoomForRentDao();
            // Gọi hàm cập nhật status thành -2
            boolean isDeleted = dao.deleteRoom(id);

            if (isDeleted) {
                // Nếu xóa thành công (hoặc thất bại), đều chuyển hướng qua SearchController
                // Dùng forward để mang theo "từ khóa tìm kiếm (keyword)" sang cho thằng Search nó tìm lại
                request.getRequestDispatcher("SearchController").forward(request, response);
            }
        } catch (Exception e) {
            log("Error at DeleteController: " + e.toString());
        }
    }
    
    /*
    try {
            int id = Integer.parseInt(request.getParameter("id"));

            RoomForRentDao dao = new RoomForRentDao();
            // Gọi hàm XÓA VĨNH VIỄN
            boolean isDeleted = dao.deleteRoomPermanently(id);

            if (isDeleted) {
                // Xóa thành công thì nhét câu thông báo vào request
                request.setAttribute("SUCCESS_MSG", "Đã xóa phòng thành công!");
            } else {
                request.setAttribute("NOT_FOUND", "Xóa thất bại, có lỗi xảy ra!");
            }
            
            // Chuyền balo sang SearchController để tìm lại danh sách cũ
            request.getRequestDispatcher("SearchController").forward(request, response);
            
        } catch (Exception e) {
            log("Error at DeleteController: " + e.toString());
        }
    
    */
    

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
