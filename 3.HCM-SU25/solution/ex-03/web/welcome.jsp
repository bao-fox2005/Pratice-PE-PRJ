<%-- 
    Document   : welcome
    Created on : Mar 20, 2026, 6:26:43 PM
    Author     : se193234_TranGiaBao
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <c:if test="${sessionScope.a == null}">
            <c:redirect url="login.jsp"/>
        </c:if>

        <h1>Welcome <span style="color: red">${a.fullName}!</span></h1>


        <a href="create.jsp">Create user</a> <br/>      
        <a href="MainController?action=ActiveMembers">Active members</a> <br/> 
        <a href="MainController?action=InactiveMembers">Inactive members</a> <br/> 
        <a href="MainController?action=Logout">Logout</a>


    </body>
</html>
