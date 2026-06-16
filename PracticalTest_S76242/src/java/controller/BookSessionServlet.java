/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.DAO.SessionDAO;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.SessionBean;
/**
 *
 * @author MRPC
 */
@WebServlet("/")
public class BookSessionServlet extends HttpServlet {
    private SessionDAO session = new SessionDAO();
   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws 
            ServletException, IOException {
    response.setContentType("text/html;charset=UTF-8");
    String action = request.getParameter("action");
        if ("book_session".equals(action)) {

        SessionBean newSession = new SessionBean();
        newSession.setStudent_name(request.getParameter("name"));
        newSession.setBranch_location(request.getParameter("location"));
        newSession.setLesson_type(request.getParameter("type"));
        newSession.setStatus(request.getParameter("status"));
        }
    }
}
    