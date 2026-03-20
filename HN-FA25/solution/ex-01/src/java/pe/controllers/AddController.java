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
import pe.model.UniversityDao;
import pe.model.UniversityDto;

/**
 *
 * @author se193234_TranGiaBao
 */
@WebServlet(name = "AddController", urlPatterns = {"/AddController"})
public class AddController extends HttpServlet {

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
        // 1. Phải ép tiếng Việt đầu tiên

        request.setCharacterEncoding("UTF-8");

        response.setContentType("text/html;charset=UTF-8");

        String url = "SearchController"; // Thêm thành công thì về trang Search

        try {

            // 2. Lấy dữ liệu từ form add.jsp
            String id = request.getParameter("id");

            String name = request.getParameter("name");

            String shortName = request.getParameter("shortName");

            String description = request.getParameter("description");

            String city = request.getParameter("city");

            String region = request.getParameter("region");

            String type = request.getParameter("type");

            int foundedYear = Integer.parseInt(request.getParameter("foundedYear"));

            String address = request.getParameter("address");
            int totalStudents = Integer.parseInt(request.getParameter("totalStudents"));

            int totalFaculties = Integer.parseInt(request.getParameter("totalFaculties"));

            boolean isDraft = request.getParameter("isDraft") != null;

            // 3. Đóng gói DTO
            UniversityDto uni = new UniversityDto(id, name, shortName, description,
                    foundedYear, address, city, region,
                    type, totalStudents, totalFaculties, isDraft);

            // 4. Gọi DAO để lưu
            UniversityDao dao = new UniversityDao();

            // RẤT QUAN TRỌNG: Kiểm tra xem ID đã tồn tại chưa để tránh lỗi sập server
            if (dao.findById(id) != null) {

                // Nếu đã tồn tại ID này rồi
                request.setAttribute("ERROR", "Lỗi: ID " + id + " đã tồn tại trong hệ thống!");

                url = "add.jsp"; // Bắt ở lại trang add để nhập lại

            } else {

                // Nếu ID chưa có thì mới thêm
                dao.add(uni);

                request.setAttribute("SUCCESS", "Thêm thành công trường mới: " + name);

            }

        } catch (Exception e) {

            log("Error at AddController: " + e.toString());

            request.setAttribute("ERROR", "Vui lòng nhập đúng định dạng số cho Năm và Khoa!");

            url = "add.jsp"; // Lỗi thì cũng bắt ở lại trang add

        } finally {

            request.getRequestDispatcher(url).forward(request, response);

        }

    }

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
