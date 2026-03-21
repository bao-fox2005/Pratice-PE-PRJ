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
import pe.model.AccountDao;
import pe.model.AccountDto;

/**
 *
 * @author se193234_TranGiaBao
 */
@WebServlet(name = "CreateController", urlPatterns = {"/CreateController"})
public class CreateController extends HttpServlet {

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
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        try {
            String username = request.getParameter("txtUsername");
            String password = request.getParameter("txtPassword");
            String fullName = request.getParameter("txtFullName");
            String phone = request.getParameter("txtPhone");
            String email = request.getParameter("txtEmail");

            AccountDao dao = new AccountDao();

            boolean isDuplicate = dao.checkDuplicateUsername(username);

            if (isDuplicate) {
                request.setAttribute("ERROR", "Username is duplicated!");
                request.getRequestDispatcher("create.jsp").forward(request, response);
            } else {
                AccountDto newAccoutn = new AccountDto(username, password, fullName, phone, email, false, 2);
                boolean isCreated = dao.addAccount(newAccoutn);
                if (isCreated) {
                    response.sendRedirect("MainController?action=InactiveMembers");
                } else {
                    request.setAttribute("ERROR", "Create failed. Please try again.");
                    request.getRequestDispatcher("create.jsp").forward(request, response);
                }
            }
        } catch (Exception e) {
e.printStackTrace();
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
