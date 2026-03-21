<%-- 
    Document   : error
    Created on : Mar 20, 2026, 6:40:10 PM
    Author     : se193234_TranGiaBao
--%>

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
        
        <h1 style="color: red">BLOCK</h1>
    </body>
</html>
