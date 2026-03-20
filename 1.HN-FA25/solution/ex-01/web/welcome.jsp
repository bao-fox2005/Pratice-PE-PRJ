<%-- 
    Document   : welcome
    Created on : Apr 26, 2025, 8:58:34 AM
    Author     : Computing Fundamental - HCM Campus
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Welcome Page</title>
    </head>
    <body>
        <!--your code here-->
        <c:if test="${sessionScope.user == null}">
            <c:redirect url="login.jsp"/>
        </c:if>
        
        <h1>Welcome <span style="color: red">${user.fullName}</span></h1>
        
        <a href="MainController?action=Logout">Logout</a>
        <br/>
        <br/>
        <a href="MainController?action=Search">Search</a>
    </body>
</html>
