/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.DAO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.SessionBean;

public class SessionDAO {
    Connection connection = null;
    private String jdbcURL ="jdbc:mysql://localhost:3306/drivesmart_db?useSSL=false&allowPublicKeyRetrieval=true";
    private String jdbcUsername = "root";
    private String jdbcPassword = "";
    
    private static final String INSERT_TRAINING_SESSIONS_SQL = "INSERT INTO Training_Sessions(student_name, branch_location, lesson_type, status) VALUES (?, ?, ?, ?);";
    private static final String SELECT_TRAINING_SESSIONS_BY_ID = "select student_name, branch_location, lesson_type, status where session_id =?";
    private static final String SELECT_ALL_TRAINING_SESSIONS = "select * from Training_Sessions";
    private static final String DELETE_TRAINING_SESSIONS_SQL = "delete from Training_Sessions where session_id = ?;";
    private static final String UPDATE_TRAINING_SESSIONS_SQL = "update Training_Sessions set student_name =?,branch_location= ?, lesson_type =?, status =? where session_id = ?;";
    private int session_id;
    
    public SessionDAO() {}
    protected Connection getConnection() {
    Connection connection = null;
    
    try {
    Class.forName("com.mysql.jdbc.Driver");
    connection = DriverManager.getConnection(jdbcURL, jdbcUsername,jdbcPassword);
    } catch (SQLException e) {
    e.printStackTrace();
    } catch (ClassNotFoundException e) {
    e.printStackTrace();
    }
    return connection;
    } 
    
    public void insertSessionBean (SessionBean session) throws SQLException {
        try (Connection connection = getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(INSERT_TRAINING_SESSIONS_SQL)){
            preparedStatement.setString(1, SessionBean.getStudent_name());
            preparedStatement.setString(2, SessionBean.getBranch_location());
            preparedStatement.setString(3, SessionBean.getLesson_type());
            preparedStatement.setString(4, SessionBean.getStatus());
            preparedStatement.executeUpdate();
        } catch(SQLException e) {
            printSQLException(e);
        }
    }
    
    public SessionBean selectSession(int session_id) throws SQLException{
       SessionBean session = null;
       try (Connection connection= getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement( SELECT_TRAINING_SESSIONS_BY_ID);){
           preparedStatement.setInt(1, session_id);
           ResultSet rs = preparedStatement.executeQuery();
           while(rs.next()){
               String student_name = rs.getString("student_name");
               String branch_location = rs.getString("branch_location");
               String lesson_type = rs.getString("lesson_type");
               String status = rs.getString("status"); 
               session = new SessionBean(session_id, student_name, branch_location, lesson_type, status);
           }
       }catch(SQLException e) {
            printSQLException(e);
        }
       return session;
       }
    
    public List<SessionBean> getAllSessions() throws SQLException, SQLException, SQLException, SQLException{
        List<SessionBean> session = new ArrayList<>();
        try (Connection connection= getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement( SELECT_ALL_TRAINING_SESSIONS);){
           ResultSet rs = preparedStatement.executeQuery();
           while(rs.next()){
               String student_name = rs.getString("student_name");
               String branch_location = rs.getString("branch_location");
               String lesson_type = rs.getString("lesson_type");
               String status = rs.getString("status");
               SessionBean.add(new SessionBean(session_id,student_name,branch_location, lesson_type, status));
    }
         }catch(SQLException e) {
            printSQLException(e);
        }
       return session;
       }
    private void printSQLException(SQLException ex) {
        for (Throwable e:ex){
            if(e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState:"+((SQLException)e).getSQLState());
                System.err.println("Error Code:"+((SQLException)e).getErrorCode());
                System.err.println("Message:"+ e.getMessage());
                Throwable t= ex.getCause();
                while(t!=null){
                    System.out.println("Cause:" + t);
                    t=t.getCause();
                }
            }
        }
    }
            
        }
    
  

