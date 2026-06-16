<%-- 
    Document   : book_session
    Created on : 16 Jun 2026, 2:50:56 PM
    Author     : MRPC
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head><title>Book Session View</title></head>
<body>
<h2>Book Session</h2>
<form action="BookSessionServlet" method="POST">
<input type="hidden" name="action" value="register">
Name: <input type="text" name="name" required><br><br>
Branch Location: <input type="text" name="location" required><br><br>
Lesson Type: <input type="text" name="type" required><br><br>
<br>
<br>
<input type="submit" value="Register">
</form>
</body>
</html>
