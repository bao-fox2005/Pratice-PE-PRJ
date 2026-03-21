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
        <c:if test="${sessionScope.account == null}">
            <c:redirect url="login.jsp"/>
        </c:if>

        
        <h1>Welcome <span>${account.fullName} !</span></h1>

        <ul>
            <li> <a href="MainController?action=Logout">Logout</a><br/></li>
            <li><a href="search.jsp">Search</a></li>
        </ul>
    </body>
</html>
