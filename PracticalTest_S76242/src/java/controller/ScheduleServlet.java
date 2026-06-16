/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import com.DAO.SessionDAO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.SessionBean;

/**
 *
 * @author MRPC
 */
public class ScheduleServlet {

@WebServlet("/")
public class BookSessionServlet extends HttpServlet {
    
 private SessionDAO sessionDAO;
 public void init() {  
    sessionDAO = new SessionDAO();
 }
 @Override
 protected void doPost(HttpServletRequest request, HttpServletResponse response) throws
    ServletException, IOException {
    doGet(request, response);
 }
     protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException { 
     try {
         String action = request.getServletPath();
         switch (action) {
             case "/new":
                 showNewForm(request, response);
                 break;
             case "/insert":
                 insertSession(request, response);
                 break;
             case "/delete":
                 deleteSession(request, response);
                 break;
             case "/edit":
                 showEditForm(request, response);
                 break;
             case "/update":
                 updateSession(request, response);
                 break;
             default:
                 listSession(request, response);
                 break;
                 
         }
     } catch (SQLException ex) {
         Logger.getLogger(BookSessionServlet.class.getName()).log(Level.SEVERE, null, ex);
     }
}
     private void listSession(HttpServletRequest request, HttpServletResponse response)
 throws SQLException, IOException, ServletException {
 List<SessionBean> listSession = SessionDAO.getAllSessions();
 request.setAttribute("listSession", listSession);
 RequestDispatcher dispatcher = request.getRequestDispatcher("book_session.jsp");
 dispatcher.forward(request, response);
 }
     private void showNewForm(HttpServletRequest request, HttpServletResponse response)
 throws ServletException, IOException {
 RequestDispatcher dispatcher = request.getRequestDispatcher("carForm.jsp");
 dispatcher.forward(request, response);
 }
     private void showEditForm(HttpServletRequest request, HttpServletResponse response)
 throws SQLException, ServletException, IOException {
 int session_id = Integer.parseInt(request.getParameter("session_id"));
 SessionBean existingSession = SessionDAO.selectSession(session_id);
 RequestDispatcher dispatcher = request.getRequestDispatcher("carForm.jsp");
 request.setAttribute("session", existingSession);
 dispatcher.forward(request, response);
 }
      private void insertSession(HttpServletRequest request, HttpServletResponse response)
 throws SQLException, IOException {
 String student_name = request.getParameter("student_name");
 String branch_location = request.getParameter("location");
 String lesson_type = request.getParameter("lesson_type");
  String status = request.getParameter("status");
 SessionBean newSession = new SessionBean(student_name, branch_location, lesson_type, status);
 SessionDAO.insertSessionBean(newSession);
 response.sendRedirect("list");
      }
}

}
